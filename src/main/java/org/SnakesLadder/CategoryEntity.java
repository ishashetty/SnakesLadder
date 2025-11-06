package org.SnakesLadder;

public class CategoryEntity {
    private int start;
    private Category category;
    private int end;


    public CategoryEntity(int start, Category category, int end) {
        this.start = start;
        this.category = category;
        this.end = end;
    }

    public int getStart() {
        return start;
    }

    public void setStep(int step) {
        this.start = step;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public int getEnd() {
        return end;
    }

    public void setNewStep(int newStep) {
        this.end = newStep;
    }


}
