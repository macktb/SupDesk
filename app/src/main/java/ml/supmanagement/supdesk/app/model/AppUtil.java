package ml.supmanagement.supdesk.app.model;

import ml.supmanagement.supdesk.app.controller.*;

/**
 * @author Mack_TB
 * @since 18/11/2021
 * @version 1.0.1
 */

public class AppUtil {
    private static SplashController splashController;
    private static ContentController container;
    private static GuiController guiController;
    private static StockController stockController;
    private static SellController sellController;

    public static SplashController getSplashController() {
        return splashController;
    }

    public static void setSplashController(SplashController splashController) {
        AppUtil.splashController = splashController;
    }

    public static void setContainer(ContentController container) {
        AppUtil.container = container;
    }

    public static ContentController getContainer() {
        return container;
    }

    public static GuiController getGuiController() {
        return guiController;
    }

    public static void setGuiController(GuiController guiController) {
        AppUtil.guiController = guiController;
    }

    public static StockController getStockController() {
        return stockController;
    }

    public static void setStockController(StockController stockController) {
        AppUtil.stockController = stockController;
    }

    public static SellController getSellController() {
        return sellController;
    }

    public static void setSellController(SellController sellController) {
        AppUtil.sellController = sellController;
    }
}
