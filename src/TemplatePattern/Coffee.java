package TemplatePattern;

class Coffee extends Beverage {
    @Override
    void addIngredient() {
        System.out.println("Adding coffee powder");
    }

    @Override
    void addExtras() {
        System.out.println("Adding milk and sugar");
    }
}
