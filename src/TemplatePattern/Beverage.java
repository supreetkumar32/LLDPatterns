package TemplatePattern;

abstract class Beverage {
    public final void prepareBeverage() {
        boilWater();
        addIngredient();
        pourIntoCup();
        addExtras();
    }

    private void boilWater() {
        System.out.println("Boiling water");
    }

    abstract void addIngredient();

    private void pourIntoCup() {
        System.out.println("Pouring into cup");
    }

    abstract void addExtras();
}
