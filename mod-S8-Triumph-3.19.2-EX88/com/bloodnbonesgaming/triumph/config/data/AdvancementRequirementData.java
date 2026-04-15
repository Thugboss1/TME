// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import java.util.ArrayList;
import java.util.List;

public class AdvancementRequirementData
{
    private final List<String[]> requirementLists;
    
    public AdvancementRequirementData() {
        this.requirementLists = new ArrayList<String[]>();
    }
    
    public void addRequirements(final String[] requirements) {
        this.requirementLists.add(requirements);
    }
    
    public String[][] buildRequirementsArray() {
        if (!this.requirementLists.isEmpty()) {
            final String[][] requirementsArray = new String[this.requirementLists.size()][];
            for (int i = 0; i < this.requirementLists.size(); ++i) {
                requirementsArray[i] = this.requirementLists.get(i);
            }
            return requirementsArray;
        }
        return null;
    }
}
