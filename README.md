Crea la interfaz Volador con estos miembros:

    • Constante ALTURA_MAXIMA_METROS = 12000.
    
    • Método abstracto volar().
    
    • Método default aterrizar().
    
    • Método default despegar(), que llama a un método private
    anunciar(String mensaje) de la propia interfaz para mostrar su texto con un
    formato común.
    
    • Método static descripcion(), que devuelve un texto que explique qué es
    un Volador.
    
Ave y Avion implementan Volador y sobrescriben volar() con un mensaje propio.
Ave usa el aterrizar() por defecto. Avion lo sobrescribe con un mensaje propio.

Clase de prueba: MainVolador, con un array Volador[]. Para cada elemento llama
a despegar(), volar() y aterrizar(). Muestra además Volador.descripcion() y la
constante.
