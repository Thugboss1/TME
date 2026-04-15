// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.render.item;

import java.util.Collections;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.function.Predicate;
import com.zeitheron.hammercore.internal.init.ItemsHC;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.minecraft.item.Item;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public enum ItemRenderingHandler
{
    INSTANCE;
    
    private final Map<Item, IItemRender> renders;
    private final Map<Item, List<IItemRender>> renderHooks;
    
    private ItemRenderingHandler() {
        this.renders = new HashMap<Item, IItemRender>();
        this.renderHooks = new HashMap<Item, List<IItemRender>>();
    }
    
    public void bindItemRender(final Item item, final IItemRender render) {
        List<IItemRender> hk = this.renderHooks.get(item);
        if (hk == null) {
            this.renderHooks.put(item, hk = new ArrayList<IItemRender>());
        }
        hk.clear();
        hk.add(render);
        Minecraft.func_71410_x().func_175599_af().func_175048_a(item, 0, "chest");
    }
    
    public void setItemRender(final Item item, final IItemRender render) {
        List<IItemRender> hk = this.renderHooks.get(item);
        if (hk == null) {
            this.renderHooks.put(item, hk = new ArrayList<IItemRender>());
        }
        hk.clear();
        hk.add(render);
        ItemsHC.rendered_items.add(item);
        ItemsHC.items.remove(item);
    }
    
    public void appendItemRender(final Item item, final IItemRender render) {
        List<IItemRender> hk = this.renderHooks.get(item);
        if (hk == null) {
            this.renderHooks.put(item, hk = new ArrayList<IItemRender>());
        }
        hk.add(render);
    }
    
    public void applyItemRender(final IItemRender render, final Predicate<Item> applier) {
        GameRegistry.findRegistry((Class)Item.class).getValuesCollection().stream().filter(applier).forEach(it -> this.appendItemRender(it, render));
    }
    
    public boolean canRender(final Item item) {
        return this.getRender(item) != null;
    }
    
    public IItemRender getRender(final Item item) {
        return this.renders.get(item);
    }
    
    public List<IItemRender> getRenderHooks(final Item item) {
        final List<IItemRender> hk = this.renderHooks.get(item);
        return (hk != null) ? hk : Collections.emptyList();
    }
}
