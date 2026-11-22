import sys
import xml.etree.ElementTree as ET
from collections import Counter, defaultdict

path = sys.argv[1] if len(sys.argv) > 1 else "build/reports/pitest/mutations.xml"
pacotes = defaultdict(Counter)
sobreviventes = Counter()

for m in ET.parse(path).getroot().iter("mutation"):
    pacote = m.findtext("mutatedClass").rsplit(".", 1)[0]
    status = m.get("status")
    detectado = m.get("detected") == "true"
    c = pacotes[pacote]
    c["total"] += 1
    if detectado:
        c["mortos"] += 1
    elif status == "NO_COVERAGE":
        c["sem_cobertura"] += 1
    else:
        c["sobreviveram"] += 1
        sobreviventes[m.findtext("mutator").rsplit(".", 1)[-1]] += 1

print(f"{'pacote':45} {'total':>6} {'mortos':>7} {'sobrev.':>8} {'sem cob.':>9} {'pontuacao':>10} {'forca':>6}")
soma = Counter()
for pacote in sorted(pacotes):
    c = pacotes[pacote]
    soma.update(c)
    cobertos = c["mortos"] + c["sobreviveram"]
    forca = 100 * c["mortos"] / cobertos if cobertos else 0
    print(f"{pacote:45} {c['total']:6} {c['mortos']:7} {c['sobreviveram']:8} {c['sem_cobertura']:9} {100*c['mortos']/c['total']:9.0f}% {forca:5.0f}%")
print("-" * 100)
cobertos = soma["mortos"] + soma["sobreviveram"]
print(f"{'TOTAL':45} {soma['total']:6} {soma['mortos']:7} {soma['sobreviveram']:8} {soma['sem_cobertura']:9} {100*soma['mortos']/soma['total']:9.0f}% {100*soma['mortos']/cobertos:5.0f}%")
print()
print("Mutantes sobreviventes por tipo de mutacao:")
for nome, n in sobreviventes.most_common(8):
    print(f"  {n:5}  {nome}")
