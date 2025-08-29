# Inventario Móvil Empresas -
Inventario Móvil Empresas es una App Android escrita en Kotlin, diseñada para el control y gestión de inventarios. Consume la API Rest Inventario Móvil Empresas que ya vimos en otro proyecto. 

### Funcionamiento
Los usuarios de la app se autentican en la misma base de datos que la API Rest y, en caso de que sea correcto, la API Rest genera un JWT para poder autenticarse en la API durante esa sesión. Durante el uso de la app, dependiendo del login que hayamos empleado (cada email de usuario está asociado a un único código de empresa) primero se descargarán los ficheros de productos de la empresa correspondiente y se volcarán a una base de datos ligera de nuestra app, SQLite. 

Una vez cargados los artículos en la app, gestionaremos la actualización del conteo de unidades o stock de productos que vayamos regstrando, bien escaneado su código de barras o bien filtrando por descripción en la lista de todos los artículos. Una vez que hayamos acabado el conteo de unidades para actualizar el stock de productos, guardaremos los cambios antes de cerrar la app, de este modo, se subirá a la API Rest un fichero con el código de la empresa y se actualizarán las unidades de los artículos que hayamos revisado y actualizado durante la sesión. 

### Ubicación y alcance de la app Android
Tanto la app Android como la API Rest de momento tienen alcance local y ambas simulan un entorno parecido al empresarial, aunque a diferente escala. Actualmente simulamos 10 empresas diferentes en nuestra base de datos y en la API, en un entorno de producción podríamos tener del orden de decenas o cientos de clientes registrados. En ese caso, habría que proporcionar exactamente el mismo servicio de gestión del inventario, conteo y cambios en el stock de su catálogo de productos. 

Para mayor información, se puede revisar el código fuente en este mismo repositorio o visitar el vídeo explicativo del funcionamiento de la app: https://youtu.be/P34T_XRdnlg