package com.demo.testim.ui;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaDestinos {

    public static final Target CAMPO_PRECIO = Target.the("campo de filtro precio")
            .locatedBy("//div[contains(@class,'price-filter')]//input");

    public static final Target SLIDER_PRECIO = Target.the("slider de precio")
            .locatedBy("//div[contains(@class,'price-filter')]//div[contains(@class,'slider')]");

    public static final Target BOTON_LOAD_MORE = Target.the("boton Load more")
            .locatedBy("//button[contains(.,'Load more')]");

    public static final Target TARJETA_DESTINO = Target.the("tarjeta de destino por nombre")
            .locatedBy("//h5[text()='{0}']/ancestor::div[contains(@class,'gallery-item')]//button[contains(.,'Book')]");
}
