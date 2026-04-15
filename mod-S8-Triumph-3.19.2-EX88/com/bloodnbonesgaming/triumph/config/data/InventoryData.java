// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.triumph.config.data;

import java.util.Iterator;
import com.bloodnbonesgaming.lib.util.script.ScriptMethodDocumentation;
import java.util.ArrayList;
import java.util.HashMap;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import java.util.List;
import net.minecraft.advancements.critereon.MinMaxBounds;
import net.minecraft.advancements.critereon.ItemPredicate;
import java.util.Map;
import com.bloodnbonesgaming.lib.util.script.ScriptClassDocumentation;

@ScriptClassDocumentation(documentationFile = "./config/triumph/documentation/dataObjects/InventoryData", classExplaination = "These are the functions which can be called on an InventoryData object.")
public class InventoryData
{
    private MinMaxBoundsData occupied;
    private MinMaxBoundsData full;
    private MinMaxBoundsData empty;
    Map<ItemPredicate, MinMaxBounds> itemPredicateList;
    private List<ItemBlockData> itemDataList;
    
    public InventoryData() {
        this.occupied = new MinMaxBoundsData();
        this.full = new MinMaxBoundsData();
        this.empty = new MinMaxBoundsData();
        this.itemPredicateList = new HashMap<ItemPredicate, MinMaxBounds>();
        this.itemDataList = new ArrayList<ItemBlockData>();
    }
    
    public InventoryPredicate buildPredicate() throws Exception {
        final MinMaxBounds occupied = this.occupied.buildBounds();
        final MinMaxBounds full = this.full.buildBounds();
        final MinMaxBounds empty = this.empty.buildBounds();
        final Map<ItemPredicate, MinMaxBounds> predicateArray = this.buildItemPredicateArray();
        if (occupied == MinMaxBounds.field_192516_a && full == MinMaxBounds.field_192516_a && empty == MinMaxBounds.field_192516_a && predicateArray.isEmpty()) {
            return InventoryPredicate.ANY;
        }
        return new InventoryPredicate(occupied, full, empty, predicateArray);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for occupied inventory slots.")
    public void setOccupiedMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for occupied inventory slots.")
    public void setOccupiedMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for occupied inventory slots.")
    public void setOccupiedMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for full inventory slots.")
    public void setFullMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for full inventory slots.")
    public void setFullMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for full inventory slots.")
    public void setFullMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "float, float", usage = "min, max", notes = "Sets the min and max values for empty inventory slots.")
    public void setEmptyMinMax(final float min, final float max) {
        this.occupied.setMinMax(min, max);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "min", notes = "Sets the min value for empty inventory slots.")
    public void setEmptyMin(final float min) {
        this.occupied.setMin(min);
    }
    
    @ScriptMethodDocumentation(args = "float", usage = "max", notes = "Sets the max value for empty inventory slots.")
    public void setEmptyMax(final float max) {
        this.occupied.setMax(max);
    }
    
    @ScriptMethodDocumentation(args = "ItemBlockData", usage = "item data", notes = "Adds a required item.")
    public void addItem(final ItemBlockData data) throws Exception {
        final MinMaxBounds count = data.count;
        data.setCount(MinMaxBounds.field_192516_a);
        this.itemPredicateList.put(data.buildItemPredicate(), count);
    }
    
    public Map<ItemPredicate, MinMaxBounds> buildItemPredicateArray() throws Exception {
        final Map<ItemPredicate, MinMaxBounds> map = new HashMap<ItemPredicate, MinMaxBounds>();
        for (final ItemBlockData data : this.itemDataList) {
            final MinMaxBounds count = data.count;
            data.setCount(MinMaxBounds.field_192516_a);
            map.put(data.buildItemPredicate(), count);
        }
        map.putAll(this.itemPredicateList);
        return map;
    }
}
