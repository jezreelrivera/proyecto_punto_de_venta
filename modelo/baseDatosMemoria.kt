    // SIMULACION DE BASE DE DATOS EN MEMORIA
    // Datos de referencia: linea HOLANDA (helados)

    //LISTAS DE PRECIOS
    val listaPrecios = listOf(
        PriceList(id = 1, name = "Zona1", dateRegister = "2016-12-18 00:00:00"),
        PriceList(id = 2, name = "Eurest", dateRegister = "2016-12-18 00:00:00"),
        PriceList(id = 3, name = "OXXO", dateRegister = "2016-12-18 00:00:00"),
        PriceList(id = 4, name = "Vig y Astur", dateRegister = "2016-12-18 00:00:00")
    )

    //SOCIOS DE NEGOCIOS
    val sociosNegocio = listOf(
        BusinessPartner(
            id = 1,
            code = "180282",
            rfc = "TTB040915CY9",
            enable = true,
            fullname = "TIENDAS TRES B SA DE CV",
            partnerType = "UNILEVER",
            phone = "015545109999"
        ),
        BusinessPartner(
            id = 2,
            code = "190327",
            rfc = "VIDG710420UI8",
            enable = true,
            fullname = "MA GUADALUPE VICENTE DOMINGUEZ",
            partnerType = "UNILEVER",
            phone = "4481034216"
        ),
        BusinessPartner(
            id = 3,
            code = "190348",
            rfc = "XAXX010101000",
            enable = true,
            fullname = "JUAN AGUILAR BECERRIL",
            partnerType = "PROPIO",
            phone = "4481692619"
        ),
        BusinessPartner(
            id = 4,
            code = "190782",
            rfc = "AEM151124N36",
            enable = true,
            fullname = "ADMINISTRACION DE EMPRESAS AL MENUDEO, S.A. DE C.V.",
            partnerType = "UNILEVER",
            phone = "4424670099"
        )
    )

    //PUNTOS DE VENTA
    val puntosVenta = listOf(
        // TIENDAS TRES B SA DE CV tiene 2 puntos de venta
        PointOfSale(
            id = 1,
            code = "180282-1",
            name = "TRES B ZONA NORTE",
            outerCode = null,
            generatesDebt = true,
            idBusinessPartnerFk = 1,
            idPriceListFk = 1
        ),
        PointOfSale(
            id = 2,
            code = "180282-2",
            name = "TRES B ZONA SUR",
            outerCode = null,
            generatesDebt = true,
            idBusinessPartnerFk = 1,
            idPriceListFk = 1
        ),
        PointOfSale(
            id = 3,
            code = "190327",
            name = "MISCELANEA VICENTE",
            outerCode = null,
            generatesDebt = true,
            idBusinessPartnerFk = 2,
            idPriceListFk = 2
        ),
        // JUAN AGUILAR BECERRIL tiene 2 puntos de venta
        PointOfSale(
            id = 4,
            code = "190348-1",
            name = "ABARROTES AGUILAR",
            outerCode = null,
            generatesDebt = true,
            idBusinessPartnerFk = 3,
            idPriceListFk = 1
        ),
        PointOfSale(
            id = 5,
            code = "190348-2",
            name = "ABARROTES AGUILAR EXPRESS",
            outerCode = null,
            generatesDebt = true,
            idBusinessPartnerFk = 3,
            idPriceListFk = 4
        ),
        PointOfSale(
            id = 6,
            code = "190782",
            name = "OXXO CENTRO QUERETARO",
            outerCode = "30556790",
            generatesDebt = false,
            idBusinessPartnerFk = 4,
            idPriceListFk = 3
        )
    )

    //PRODUCTOS HOLANDA
    val productos = listOf(
        Products(
            id = 1,
            code = "68473071",
            productName = "HOLANDA MAGNUM DOUBLE RASPBERRY 25X93ML",
            description = "HOLANDA MAGNUM DOUBLE RASPBERRY 25X93ML",
            barcode = "7506306415881",
            enable = true,
            onlyPromo = false
        ),
        Products(
            id = 2,
            code = "68307299",
            productName = "HOLANDA VIENNETTA CAPUCCINO 6X650ML",
            description = "HOLANDA VIENNETTA CAPUCCINO 6X650ML",
            barcode = "8711327446045",
            enable = true,
            onlyPromo = false
        ),
        Products(
            id = 3,
            code = "68637382",
            productName = "HOLANDA PALETA CHOCOMILK 40X35ML",
            description = "HOLANDA PALETA CHOCOMILK 40X35ML",
            barcode = "7506306416673",
            enable = true,
            onlyPromo = false
        ),
        Products(
            id = 4,
            code = "68630437",
            productName = "HOLANDA MAGNUM VEGAN 25X80ML",
            description = "HOLANDA MAGNUM VEGAN 25X80ML",
            barcode = "7506306416666",
            enable = true,
            onlyPromo = false
        ),
        Products(
            id = 5,
            code = "68572140",
            productName = "HOLANDA CORNETTO SNICKERS 24X100ML",
            description = "HOLANDA CORNETTO SNICKERS 24X100ML",
            barcode = "7506306416420",
            enable = true,
            onlyPromo = false
        ),
        Products(
            id = 6,
            code = "68593078",
            productName = "HOLANDA CORNETTO M&MS 24X100ML",
            description = "HOLANDA CORNETTO M&MS 24X100ML",
            barcode = "7506306416505",
            enable = true,
            onlyPromo = false
        )
        
    )

    val existencias = listOf(
        WarehouseExistence(
            id = 1,
            idProductsFk = 1,
            code = "68473071",
            quantity = "100"
        ),
        WarehouseExistence(
            id = 2,
            idProductsFk = 2,
            code = "68307299",
            quantity = "150"
        ),
        WarehouseExistence(
            id = 3,
            idProductsFk = 3,
            code = "68637382",
            quantity = "200"
        ),
        WarehouseExistence(
            id = 4,
            idProductsFk = 4,
            code = "68630437",
            quantity = "200"
        ),
        WarehouseExistence(
            id = 5,
            idProductsFk = 5,
            code = "68572140",
            quantity = "200"
        ),
        WarehouseExistence(
            id = 6,
            idProductsFk = 6,
            code = "68593078",
            quantity = "200"
        )
    )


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