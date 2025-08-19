#!/bin/bash
# check-file-sizes.sh
# Script para verificar arquivos grandes antes do commit no Git

echo "🔍 Verificando arquivos grandes no projeto..."
echo "================================================"

# Limiar de 90MB em bytes
MAX_SIZE=94371840

# Encontrar arquivos maiores que 90MB
echo "📦 Procurando arquivos > 90MB..."
large_files=$(find . -type f -size +90M 2>/dev/null)

if [ -n "$large_files" ]; then
    echo "⚠️  ARQUIVOS GRANDES ENCONTRADOS (> 90MB):"
    echo "$large_files" | while read file; do
        size=$(du -h "$file" | cut -f1)
        echo "   📁 $file ($size)"
    done
    echo ""
    echo "❌ Estes arquivos devem ser adicionados ao .gitignore ou usar Git LFS"
    echo ""
else
    echo "✅ Nenhum arquivo > 90MB encontrado"
fi

# Verificar arquivos entre 50-90MB
echo "📦 Procurando arquivos entre 50-90MB..."
medium_files=$(find . -type f -size +50M -size -90M 2>/dev/null)

if [ -n "$medium_files" ]; then
    echo "⚠️  ARQUIVOS MÉDIOS ENCONTRADOS (50-90MB):"
    echo "$medium_files" | while read file; do
        size=$(du -h "$file" | cut -f1)
        echo "   📁 $file ($size)"
    done
    echo ""
    echo "💡 Considere usar Git LFS para estes arquivos"
    echo ""
else
    echo "✅ Nenhum arquivo entre 50-90MB encontrado"
fi

# Verificar build files que devem ser ignorados
echo "📦 Verificando arquivos de build..."
build_files=$(find . -path "*/build/*" -o -path "*/.gradle/*" -o -name "*.apk" -o -name "*.aab" 2>/dev/null)

if [ -n "$build_files" ]; then
    echo "🔧 ARQUIVOS DE BUILD ENCONTRADOS:"
    echo "$build_files" | head -10 | while read file; do
        if [ -f "$file" ]; then
            size=$(du -h "$file" | cut -f1)
            echo "   📁 $file ($size)"
        fi
    done
    if [ $(echo "$build_files" | wc -l) -gt 10 ]; then
        echo "   ... e mais $(( $(echo "$build_files" | wc -l) - 10 )) arquivos"
    fi
    echo ""
    echo "💡 Estes arquivos são ignorados pelo .gitignore"
    echo ""
fi

# Estatísticas gerais
echo "📊 ESTATÍSTICAS DO PROJETO:"
echo "   📁 Total de arquivos: $(find . -type f | wc -l)"
echo "   📦 Tamanho total: $(du -sh . | cut -f1)"
echo "   🗂️  Arquivos Java: $(find . -name "*.java" | wc -l)"
echo "   📱 Arquivos XML: $(find . -name "*.xml" | wc -l)"
echo "   🔧 Arquivos Gradle: $(find . -name "*.gradle" | wc -l)"

echo ""
echo "✅ Verificação concluída!"
echo ""
echo "💡 DICAS:"
echo "   - Use 'git add .' apenas após verificar que não há arquivos grandes"
echo "   - Arquivos > 90MB devem usar Git LFS"
echo "   - O .gitignore já está configurado para ignorar builds e arquivos grandes"
