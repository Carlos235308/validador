public boolean validarLlaves(String secuencia) {
    Pila pila = new Pila();

    for (int i = 0; i < secuencia.length(); i++) {
        char simbolo = secuencia.charAt(i);

        if (simbolo == '{') {
            pila.apilar(simbolo);
        }
        else if (simbolo == '}') {
            if (pila.estaVacia()) {
                return false;
            }
            try {
                pila.desapilar();
            } catch (ListaVaciaException e) {
                return false;
            }
        }
    }
    return pila.estaVacia();
}