y#!/bin/bash

# Verzeichnis für die Ausgabedateien
output_dir="output_pdfs"
mkdir -p "$output_dir"

# Schleife über alle DOT-Dateien
for i in {1..15}; do
    dot_file="tree_step_${i}.dot"
    svg_file="tree_step_${i}.svg"
    pdf_file="${output_dir}/tree_step_${i}.pdf"

    # 1. Konvertiere DOT zu SVG mit Graphviz
    dot -Tsvg "$dot_file" -o "$svg_file"

    # 2. Konvertiere SVG zu PDF mit rsvg-convert
    rsvg-convert -f pdf -o "$pdf_file" "$svg_file"

    # Optional: Lösche die temporäre SVG-Datei
    rm "$svg_file"

    echo "Konvertiert: $dot_file -> $pdf_file"
done

echo "Alle Dateien wurden in PDFs konvertiert und im Verzeichnis '$output_dir' gespeichert."
