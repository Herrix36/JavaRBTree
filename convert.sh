#!/bin/bash
for svg_file in *.svg; do
    pdf_file="${svg_file%.svg}.pdf"
    rsvg-convert -f pdf -o "$pdf_file" "$svg_file"
done
