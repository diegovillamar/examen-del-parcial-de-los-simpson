# EXAMEN DE DESARROLLO MÓVIL - SimpsonsLemas

## Descripción del Proyecto

La aplicación **SimpsonsLemas** es una aplicación Android que muestra una lista de personajes de Los Simpsons obtenidos de una API REST. La aplicación permite visualizar los personajes en un RecyclerView con paginación infinita y, al hacer clic en un personaje, muestra sus detalles en una segunda actividad.

## Estado Actual del Proyecto

El proyecto está parcialmente implementado. La funcionalidad de listado y paginación está completa, pero faltan dos funcionalidades críticas que debes implementar:

1. **Navegación desde el RecyclerView a la pantalla de detalles**
2. **Mostrar los datos del personaje en la pantalla de detalles**

## Tareas a Realizar

### TAREA 1: Implementar Serializable en la clase Personajes

**Ubicación:** `app/src/main/java/com/game/simpsonslemas/models/Personajes.java`

**Objetivo:** Hacer que la clase `Personajes` implemente la interfaz `Serializable` para poder pasar objetos de esta clase entre Activities usando Intents.

**Pasos a seguir:**
1. Modifica la declaración de la clase para que implemente `Serializable`
2. Agrega el import necesario: `import java.io.Serializable;`
3. Opcionalmente, agrega un campo `serialVersionUID` para compatibilidad (aunque no es estrictamente necesario)

**Ejemplo de cómo debe quedar:**
```java
public class Personajes implements Serializable {
    // ... resto del código
}
```

---

### TAREA 2: Implementar Click Listener sobre el LinearLayout en el Adapter

**Ubicación:** `app/src/main/java/com/game/simpsonslemas/adapter/SimpsonAdapter.java`

**Objetivo:** Implementar un click listener sobre el LinearLayout principal del item en el método `onBindViewHolder` para que cuando el usuario haga clic en un item del RecyclerView, se navegue a `DetailsActivity` pasando el objeto `Personajes` seleccionado.

**Pasos a seguir:**
1. En el método `onBindViewHolder`, después de configurar todos los datos del ViewHolder, obtén una referencia al LinearLayout principal del item
   - El LinearLayout tiene el ID `ll_item_container` (ya está definido en el layout XML)
   - Puedes obtenerlo usando: `holder.itemView.findViewById(R.id.ll_item_container)`
2. Establece un click listener sobre ese LinearLayout usando `setOnClickListener()`
3. Dentro del click listener:
   - Obtén el objeto `Personajes` de la posición actual usando `lstPersonajes.get(position)`
   - Crea un `Intent` para abrir `DetailsActivity` usando el contexto del `itemView`
   - Agrega el objeto `Personajes` como extra al Intent usando la clave `"PERSONAJE"`
   - Inicia la actividad usando `startActivity()`

**Pistas:**
- Usa `linearLayout.setOnClickListener()` donde `linearLayout` es la referencia obtenida
- El contexto se obtiene con `holder.itemView.getContext()`
- Para pasar el objeto: `intent.putExtra("PERSONAJE", objPersonaje)`
- Para iniciar la actividad: `context.startActivity(intent)`

**Import necesario:**
```java
import android.content.Intent;
import android.widget.LinearLayout;
import com.game.simpsonslemas.DetailsActivity;
```

---

### TAREA 3: Mostrar Datos del Personaje en DetailsActivity

**Ubicación:** `app/src/main/java/com/game/simpsonslemas/DetailsActivity.java`

**Objetivo:** Implementar la lógica para recibir el objeto `Personajes` del Intent y mostrar todos sus datos en los componentes de la interfaz.

**Pasos a seguir:**

1. **Obtener el objeto Personajes del Intent:**
   - Usa `getIntent().getSerializableExtra("PERSONAJE")` (usa la misma clave que usaste en el Intent)
   - Haz un cast a `Personajes`
   - Valida que el objeto no sea `null` antes de continuar

2. **Cargar la imagen del personaje:**
   - Construye la URL completa: `"https://cdn.thesimpsonsapi.com/200" + objPersonaje.getPortrait_path()`
   - Usa `Picasso.get().load(urlImagen).into(imgPersonaje)` para cargar la imagen

3. **Mostrar el nombre:**
   - Usa `tvNombrePersonaje.setText(objPersonaje.getName())`

4. **Mostrar la ocupación:**
   - Usa `tvOcupacionPersonaje.setText(objPersonaje.getOccupation())`

5. **Mostrar la edad:**
   - Si `objPersonaje.getAge() == 0`, oculta el TextView usando `tvEdadPersonaje.setVisibility(View.GONE)`
   - Si la edad es diferente de 0, muestra el TextView y establece el texto: `tvEdadPersonaje.setVisibility(View.VISIBLE)` y `tvEdadPersonaje.setText(String.valueOf(objPersonaje.getAge()))`

6. **Mostrar el estado (status):**
   - Si el estado es `"Deceased"` (ignorando mayúsculas/minúsculas):
     - Establece el fondo: `tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_deceased_textview))`
     - Establece el color del texto: `tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.red))`
   - Si el estado es diferente:
     - Establece el fondo: `tvEstadoPersonaje.setBackground(ContextCompat.getDrawable(this, R.drawable.rectangle_alive_textview))`
     - Establece el color del texto: `tvEstadoPersonaje.setTextColor(ContextCompat.getColor(this, R.color.green))`
   - Finalmente, establece el texto: `tvEstadoPersonaje.setText(objPersonaje.getStatus())`

7. **Mostrar la frase:**
   - Obtén el array de frases: `String[] frases = objPersonaje.getPhrases()`
   - Si el array no es null y tiene al menos un elemento, muestra la primera frase
   - Si no hay frases, muestra "Sin frase"
   - Usa `tvFrasePersonaje.setText()` para establecer el texto

**Imports necesarios:**
```java
import androidx.core.content.ContextCompat;
import com.game.simpsonslemas.models.Personajes;
import com.squareup.picasso.Picasso;
```

---

## Criterios de Evaluación

### TAREA 1 (1 punto)
- ✅ La clase `Personajes` implementa `Serializable` correctamente
- ✅ Se agregó el import necesario

### TAREA 2 (2 puntos)
- ✅ Se obtiene correctamente la referencia al LinearLayout con ID `ll_item_container`
- ✅ Se establece el click listener sobre el LinearLayout (no sobre el itemView)
- ✅ Se crea correctamente el Intent para abrir `DetailsActivity`
- ✅ Se pasa el objeto `Personajes` como extra en el Intent con la clave "PERSONAJE"
- ✅ Se inicia la actividad correctamente
- ✅ La navegación funciona al hacer clic en un item

### TAREA 3 (2 puntos)
- ✅ Se obtiene correctamente el objeto `Personajes` del Intent
- ✅ Se valida que el objeto no sea null
- ✅ Se carga la imagen del personaje usando Picasso con la URL correcta
- ✅ Se muestran todos los datos: nombre, ocupación, edad, estado y frase
- ✅ La lógica de visibilidad de la edad funciona correctamente (ocultar si es 0)
- ✅ La lógica de colores y fondos del estado funciona correctamente (Deceased = rojo, otros = verde)
- ✅ Se maneja correctamente el caso cuando no hay frases (mostrar "Sin frase")

**Total: 5 puntos**

---

## Notas Importantes

1. **Clave del Intent:** Asegúrate de usar la misma clave (`"PERSONAJE"`) tanto al enviar el Intent desde el Adapter como al recibirlo en DetailsActivity.

2. **Manejo de null:** Siempre valida que los objetos no sean null antes de usarlos para evitar `NullPointerException`.

3. **Contexto:** En el Adapter, usa `holder.itemView.getContext()` para obtener el contexto necesario para crear el Intent.

4. **Picasso:** La URL de las imágenes debe construirse concatenando `"https://cdn.thesimpsonsapi.com/200"` con el `portrait_path` del personaje.

5. **Testing:** Prueba la aplicación haciendo clic en diferentes personajes para verificar que:
   - La navegación funciona correctamente
   - Todos los datos se muestran correctamente
   - Los casos especiales (edad 0, sin frases, estados diferentes) funcionan bien

---

## Estructura del Proyecto

```
app/src/main/java/com/game/simpsonslemas/
├── MainActivity.java              (✅ Completo - No modificar)
├── DetailsActivity.java           (⚠️ Completar - TAREA 3)
├── adapter/
│   └── SimpsonAdapter.java        (⚠️ Completar - TAREA 2)
├── models/
│   ├── Personajes.java            (⚠️ Completar - TAREA 1)
│   └── SimpsonResponse.java       (✅ Completo - No modificar)
└── services/
    └── SimpsonApiService.java     (✅ Completo - No modificar)
```

---

## Tiempo Estimado

- TAREA 1: 5 minutos
- TAREA 2: 15 minutos
- TAREA 3: 25 minutos
- **Total: 45 minutos**

---

## Preguntas Frecuentes

**P: ¿Puedo modificar otros archivos además de los mencionados?**  
R: No, solo debes modificar los archivos indicados en las tareas.

**P: ¿Qué pasa si el personaje no tiene imagen?**  
R: Picasso manejará automáticamente el error y mostrará un placeholder o dejará la imagen vacía.

**P: ¿Debo agregar validaciones adicionales?**  
R: Solo las mencionadas en las tareas. No es necesario agregar validaciones adicionales.

**P: ¿Puedo usar Parcelable en lugar de Serializable?**  
R: No, para este examen debes usar Serializable como se indica en las instrucciones.

---

¡Buena suerte!

