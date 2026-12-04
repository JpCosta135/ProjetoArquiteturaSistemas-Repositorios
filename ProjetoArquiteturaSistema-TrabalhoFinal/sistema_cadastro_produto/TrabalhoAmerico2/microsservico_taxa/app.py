from flask import Flask, request, jsonify
from flask_cors import CORS

app = Flask(__name__)
CORS(app)  # Permite comunicação entre portas diferentes

# Endpoint REST do Microsserviço auxiliar
@app.route('/api/calcular-taxa', methods=['GET'])
def calcular_taxa():
    # Captura o parâmetro ?valor= da URL
    valor = float(request.args.get('valor', 0))
    
    # Regra de negócio isolada neste microsserviço (15% de taxa)
    taxa = round(valor * 0.15, 2)
    valor_final = round(valor + taxa, 2)
    
    return jsonify({
        "valorOriginal": valor,
        "taxaAplicada": taxa,
        "valorFinal": valor_final
    })

if __name__ == '__main__':
    print("Microsserviço Python rodando na porta 5000...")
    app.run(port=5000)