

//Función para obtener la existencia de un producto dado su codigo y/o identificador
fun getExistenceByProduct(code: String, idProduct: Int?=null): String?{
    val existencia = existencias
    println(existencia)
    return null /*when {
        idProduct==null-> { 
            existencia.firstOrNull{ fon ->
                fon.code.toInt() == code.toInt()
                
                }?.quantity
        }
        else-> {
            existencia.firstOrNull{ fon ->
                fon.code.toInt() == code.toInt() && fon.idProductsFk.toInt() == idProduct.toInt()
                
                }?.quantity
        }
    }*/
} 

getExistenceByProduct("68473071")