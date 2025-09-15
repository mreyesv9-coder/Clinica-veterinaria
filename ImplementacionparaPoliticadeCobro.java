// Clases concretas para políticas de cobro
class PoliticaBasica implements PoliticaCobro {

    public double aplicarPolitica(double costoBase) {
        return costoBase;
        // Sin descuentos y recargos
    }
}

class PoliticaDescuento implements PoliticaCobro {
    public double aplicarPolitica(double costoBase) {
        return costoBase * 0.9; // 10% de descuento
}
}
