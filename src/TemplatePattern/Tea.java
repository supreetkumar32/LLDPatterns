package TemplatePattern;

class Tea extends Beverage {
    @Override
    void addIngredient() {
        System.out.println("Adding tea powder");
    }

    @Override
    void addExtras() {
        System.out.println("Adding lemon");
    }
}
