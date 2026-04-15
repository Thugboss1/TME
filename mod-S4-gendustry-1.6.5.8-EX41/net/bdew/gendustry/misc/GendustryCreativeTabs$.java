// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.misc;

import net.bdew.gendustry.items.GeneTemplate$;
import net.minecraft.item.Item;
import net.bdew.gendustry.items.GeneSample$;
import scala.Function0;
import net.minecraft.block.Block;
import net.bdew.gendustry.machines.apiary.BlockApiary$;
import net.minecraft.item.ItemStack;
import scala.runtime.AbstractFunction0;
import scala.Serializable;
import net.bdew.lib.CreativeTabContainer;

public final class GendustryCreativeTabs$ extends CreativeTabContainer
{
    public static final GendustryCreativeTabs$ MODULE$;
    private final CreativeTabContainer.Tab main;
    private final CreativeTabContainer.Tab samples;
    private final CreativeTabContainer.Tab templates;
    
    static {
        new GendustryCreativeTabs$();
    }
    
    public CreativeTabContainer.Tab main() {
        return this.main;
    }
    
    public CreativeTabContainer.Tab samples() {
        return this.samples;
    }
    
    public CreativeTabContainer.Tab templates() {
        return this.templates;
    }
    
    private GendustryCreativeTabs$() {
        MODULE$ = this;
        this.main = new CreativeTabContainer.Tab((CreativeTabContainer)this, "bdew.gendustry", (Function0)new Serializable() {
            public final ItemStack apply() {
                return new ItemStack((Block)BlockApiary$.MODULE$);
            }
        });
        this.samples = new CreativeTabContainer.Tab((CreativeTabContainer)this, "bdew.samples", (Function0)new Serializable() {
            public final ItemStack apply() {
                return new ItemStack((Item)GeneSample$.MODULE$);
            }
        });
        this.templates = new CreativeTabContainer.Tab((CreativeTabContainer)this, "bdew.templates", (Function0)new Serializable() {
            public final ItemStack apply() {
                return new ItemStack((Item)GeneTemplate$.MODULE$);
            }
        });
    }
}
