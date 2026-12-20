package com.avyukti.drools.model;

import java.util.List;

public class ExpensePolicy {
    private List<String> restrictedCategories;

    public ExpensePolicy(List<String> restrictedCategories) {
        this.restrictedCategories = restrictedCategories;
    }

    public List<String> getRestrictedCategories() { return restrictedCategories; }
}