#!/usr/bin/env bash
set -euo pipefail

# Publica o BigMilkGuitar no GitHub (repositório público + Release v1.0.0 com APK assinado).
# Pré-requisito: estar logado no GitHub CLI (`gh auth login`).

ROOT_DIR="$(cd "$(dirname "$0")/.." && pwd)"
REPO_NAME="${1:-BigMilkGuitar}"
TAG="v1.0.0"

cd "$ROOT_DIR"

if ! command -v gh >/dev/null 2>&1; then
  echo "Erro: GitHub CLI (gh) não encontrado. Instale com: brew install gh"
  exit 1
fi

if ! gh auth status >/dev/null 2>&1; then
  echo "Você ainda não está autenticado no GitHub CLI."
  echo "Iniciando 'gh auth login'..."
  gh auth login --web -p https
fi

if [ ! -f "$ROOT_DIR/release-pack/BigMilkGuitar-v1.0.0.apk" ]; then
  echo "Erro: release-pack/BigMilkGuitar-v1.0.0.apk não encontrado."
  exit 1
fi

GH_USER=$(gh api user --jq .login)
echo "Publicando em https://github.com/$GH_USER/$REPO_NAME ..."

if ! git remote get-url origin >/dev/null 2>&1; then
  gh repo create "$REPO_NAME" \
    --public \
    --source="$ROOT_DIR" \
    --remote=origin \
    --description "Free standalone Guitar Tuner & Haptic Metronome for Wear OS" \
    --push
else
  git push -u origin main
fi

if gh release view "$TAG" >/dev/null 2>&1; then
  echo "Release $TAG já existe. Atualizando assets..."
  gh release upload "$TAG" \
    "$ROOT_DIR/release-pack/BigMilkGuitar-v1.0.0.apk" \
    "$ROOT_DIR/release-pack/SHA256SUMS.txt" \
    --clobber
else
  gh release create "$TAG" \
    "$ROOT_DIR/release-pack/BigMilkGuitar-v1.0.0.apk" \
    "$ROOT_DIR/release-pack/SHA256SUMS.txt" \
    --title "BigMilkGuitar v1.0.0" \
    --notes-file "$ROOT_DIR/release-pack/RELEASE_NOTES.md"
fi

echo ""
echo "======================================================"
echo "BigMilkGuitar publicado com sucesso!"
echo "Repositório : https://github.com/$GH_USER/$REPO_NAME"
echo "Download APK: https://github.com/$GH_USER/$REPO_NAME/releases/tag/$TAG"
echo ""
echo "Opcional — ativar site gratuito (GitHub Pages):"
echo "  GitHub -> Settings -> Pages -> Branch: main / Folder: /docs"
echo "  Site: https://$GH_USER.github.io/$REPO_NAME/"
echo "======================================================"
