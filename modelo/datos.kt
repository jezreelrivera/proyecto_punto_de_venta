
//SOCIO DE NEGOCIOS
data class BusinessPartner(
    val id: Int,
    val code: String,
    val rfc: String,
    val enable: Boolean,
    val fullname: String,
    val partnerType: String,
    val phone: String?
)

//PUNTO DE VENTA
data class PointOfSale(
    val id: Int,
    val code: String,
    val name: String,
    val outerCode: String?,
    val generatesDebt: Boolean,
    val idBusinessPartnerFk: Int?,
    val idPriceListFk: Int?
)

//PRODUCTOS
data class Products(
    val id: Int,
    val code: String,
    val productName: String,
    val description: String,
    val barcode: String,
    val enable: Boolean,
    val onlyPromo: Boolean
)

//LISTA DE PRECIOS
data class PriceList(
    val id: Int,
    val name: String,
    val dateRegister: String?
)

//PRODUCTOS EN LISTAS DE PRECIOS
data class ProductsPriceList(
    val id: Int,
    val code: String,
    val productName: String,
    val enable: Boolean,
    val price: Double,
    var idPriceListFk: Int
)

//EXISTENCIA EN INVENTARIO
data class WarehouseExistence(
    val id: Int,
    val idProductsFk: Int,
    val code: String,
    val quantity: String
)