// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.compatibility.StackHelper;
import net.minecraft.item.ItemStack;
import java.lang.reflect.InvocationTargetException;
import com.google.common.base.Throwables;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import java.util.Locale;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.rwtema.extrautils2.tile.tesr.ITESRHook;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.tile.tesr.ITESRHookSimple;
import com.rwtema.extrautils2.backend.XUItemBlock;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import com.google.common.collect.HashMultimap;
import net.minecraft.tileentity.TileEntity;
import java.util.HashMap;
import com.rwtema.extrautils2.backend.XUBlock;

public abstract class BlockEntry<T extends XUBlock> extends Entry<T> implements IItemStackMaker
{
    public static final HashMap<Class<? extends TileEntity>, XUBlock> tileToBlockMap;
    public static final HashMultimap<Class<? extends TileEntity>, Block> tileToBlocksMap;
    public static HashMap<ResourceLocation, Block> blockMap;
    public Class<? extends TileEntity>[] teClazzes;
    public Class<? extends ItemBlock> itemClass;
    
    @SafeVarargs
    public BlockEntry(final String name, final Class<? extends TileEntity>... teClazzes) {
        super(name);
        this.itemClass = XUItemBlock.class;
        this.teClazzes = teClazzes;
    }
    
    public static void registerTile(final Class<? extends TileEntity> teClazz) {
        if (ITESRHookSimple.class.isAssignableFrom(teClazz)) {
            ExtraUtils2.proxy.registerTESROther(teClazz);
        }
        else if (ITESRHook.class.isAssignableFrom(teClazz)) {
            ExtraUtils2.proxy.registerTESR(teClazz);
        }
        GameRegistry.registerTileEntity((Class)teClazz, "XU2:" + teClazz.getSimpleName());
    }
    
    public static <T extends XUBlock> Pair<T, ItemBlock> registerBlockItemCombo(final T value, final Class<? extends ItemBlock> itemClass, final String name) {
        final ResourceLocation location = new ResourceLocation("extrautils2:" + name.toLowerCase(Locale.ENGLISH));
        value.setRegistryName(location);
        CompatHelper112.register(value);
        BlockEntry.blockMap.put(location, value);
        if (itemClass != null) {
            try {
                final ItemBlock itemBlock = (ItemBlock)itemClass.getConstructor(Block.class).newInstance(value);
                itemBlock.setRegistryName(location);
                CompatHelper112.register(itemBlock);
                ItemEntry.itemMap.put(location, (Item)itemBlock);
                return (Pair<T, ItemBlock>)Pair.of((Object)value, (Object)itemBlock);
            }
            catch (final InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw Throwables.propagate((Throwable)e);
            }
        }
        return (Pair<T, ItemBlock>)Pair.of((Object)value, (Object)null);
    }
    
    public <K extends BlockEntry<T>> K setItemClass(final Class<? extends ItemBlock> clazz) {
        this.itemClass = clazz;
        return (K)this;
    }
    
    @Override
    public void preInitRegister() {
        this.value.setBlockName("extrautils2:" + this.name.toLowerCase(Locale.ENGLISH));
        registerBlockItemCombo(this.value, this.itemClass, this.name);
        for (final Class<? extends TileEntity> teClazz : this.teClazzes) {
            BlockEntry.tileToBlockMap.putIfAbsent(teClazz, this.value);
            BlockEntry.tileToBlocksMap.put((Object)teClazz, (Object)this.value);
            registerTile(teClazz);
        }
    }
    
    @Override
    public ItemStack newStack(final int amount, final int meta) {
        if (this.value == null || this.itemClass == null) {
            return StackHelper.empty();
        }
        return new ItemStack((Block)this.value, amount, meta);
    }
    
    public ItemStack newStack(final int amount, final IBlockState state) {
        if (this.value == null || this.itemClass == null) {
            return StackHelper.empty();
        }
        return this.newStack(amount, this.value.xuBlockState.getDropMetaFromState(state));
    }
    
    public ItemStack newStack(final int amount, final Object... properties) {
        if (this.value == null || this.itemClass == null) {
            return StackHelper.empty();
        }
        IBlockState state = this.value.func_176223_P();
        for (int i = 0; i < properties.length; i += 2) {
            state = state.func_177226_a((IProperty)properties[i], (Comparable)properties[i + 1]);
        }
        return this.newStack(amount, state);
    }
    
    static {
        tileToBlockMap = new HashMap<Class<? extends TileEntity>, XUBlock>();
        tileToBlocksMap = HashMultimap.create();
        BlockEntry.blockMap = new HashMap<ResourceLocation, Block>();
    }
}
