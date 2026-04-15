// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render;

import scala.Function1;
import scala.collection.Seq;
import net.bdew.lib.BdLib$;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import scala.Predef$;
import scala.Predef;
import net.bdew.lib.Client$;
import net.minecraft.client.renderer.color.IBlockColor;
import net.bdew.lib.block.BaseBlock;
import net.minecraft.client.renderer.color.IItemColor;
import net.bdew.lib.items.BaseItem;
import scala.collection.immutable.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public final class ColorHandlers$
{
    public static final ColorHandlers$ MODULE$;
    private Map<BaseItem, IItemColor> itemHandlers;
    private Map<BaseBlock, IBlockColor> blockHandlers;
    
    static {
        new ColorHandlers$();
    }
    
    public Map<BaseItem, IItemColor> itemHandlers() {
        return this.itemHandlers;
    }
    
    public void itemHandlers_$eq(final Map<BaseItem, IItemColor> x$1) {
        this.itemHandlers = x$1;
    }
    
    public Map<BaseBlock, IBlockColor> blockHandlers() {
        return this.blockHandlers;
    }
    
    public void blockHandlers_$eq(final Map<BaseBlock, IBlockColor> x$1) {
        this.blockHandlers = x$1;
    }
    
    public void register(final BaseItem item, final IItemColor handler) {
        if (Client$.MODULE$.itemColors() == null) {
            this.itemHandlers_$eq((Map<BaseItem, IItemColor>)this.itemHandlers().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)item), (Object)handler)));
        }
        else {
            Client$.MODULE$.itemColors().func_186730_a(handler, new Item[] { item });
        }
    }
    
    public void register(final BaseBlock block, final IBlockColor handler) {
        if (Client$.MODULE$.blockColors() == null) {
            this.blockHandlers_$eq((Map<BaseBlock, IBlockColor>)this.blockHandlers().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)block), (Object)handler)));
        }
        else {
            Client$.MODULE$.blockColors().func_186722_a(handler, new Block[] { block });
        }
    }
    
    public void addDelayed() {
        BdLib$.MODULE$.logInfo("Adding delayed color handlers", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
        this.itemHandlers().withFilter((Function1)new ColorHandlers$$anonfun$addDelayed.ColorHandlers$$anonfun$addDelayed$1()).foreach((Function1)new ColorHandlers$$anonfun$addDelayed.ColorHandlers$$anonfun$addDelayed$2());
        this.blockHandlers().withFilter((Function1)new ColorHandlers$$anonfun$addDelayed.ColorHandlers$$anonfun$addDelayed$3()).foreach((Function1)new ColorHandlers$$anonfun$addDelayed.ColorHandlers$$anonfun$addDelayed$4());
        this.itemHandlers_$eq((Map<BaseItem, IItemColor>)Predef$.MODULE$.Map().empty());
        this.blockHandlers_$eq((Map<BaseBlock, IBlockColor>)Predef$.MODULE$.Map().empty());
    }
    
    private ColorHandlers$() {
        MODULE$ = this;
        this.itemHandlers = (Map<BaseItem, IItemColor>)Predef$.MODULE$.Map().empty();
        this.blockHandlers = (Map<BaseBlock, IBlockColor>)Predef$.MODULE$.Map().empty();
    }
}
