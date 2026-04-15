// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.block;

import net.bdew.lib.Misc$;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import scala.collection.Seq;
import scala.Predef$;
import scala.collection.mutable.StringBuilder;
import net.bdew.lib.BdLib$;
import net.bdew.lib.Client$;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.item.Item;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.common.property.ExtendedBlockState;
import net.minecraftforge.common.property.IUnlistedProperty;
import scala.reflect.ClassTag$;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import scala.collection.immutable.List$;
import scala.collection.immutable.List;

public abstract class BaseBlockMixin$class
{
    public static List getProperties(final BaseBlockMixin $this) {
        return List$.MODULE$.empty();
    }
    
    public static List getUnlistedProperties(final BaseBlockMixin $this) {
        return List$.MODULE$.empty();
    }
    
    public static final BlockStateContainer createBlockState(final BaseBlockMixin $this) {
        final List normal = $this.getProperties();
        final List unlisted = $this.getUnlistedProperties();
        return (BlockStateContainer)(unlisted.isEmpty() ? new BlockStateContainer((Block)$this, (IProperty[])normal.toSeq().toArray(ClassTag$.MODULE$.apply((Class)IProperty.class))) : new ExtendedBlockState((Block)$this, (IProperty[])normal.toArray(ClassTag$.MODULE$.apply((Class)IProperty.class)), (IUnlistedProperty[])unlisted.toArray(ClassTag$.MODULE$.apply((Class)IUnlistedProperty.class))));
    }
    
    public static void setDefaultBlockState(final BaseBlockMixin $this, final IBlockState bs) {
        $this.net$bdew$lib$block$BaseBlockMixin$$super$setDefaultState(bs);
    }
    
    @SideOnly(Side.CLIENT)
    public static void registerItemModels(final BaseBlockMixin $this) {
        ModelLoader.setCustomModelResourceLocation(Item.func_150898_a((Block)$this), 0, new ModelResourceLocation(((IForgeRegistryEntry.Impl)$this).getRegistryName(), "inventory"));
        if (Client$.MODULE$.minecraft().func_175599_af() != null) {
            BdLib$.MODULE$.logDebug(new StringBuilder().append((Object)"Registering late item model for ").append((Object)((IForgeRegistryEntry.Impl)$this).getRegistryName()).toString(), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            Client$.MODULE$.minecraft().func_175599_af().func_175037_a().func_178086_a(Item.func_150898_a((Block)$this), 0, new ModelResourceLocation(((IForgeRegistryEntry.Impl)$this).getRegistryName(), "inventory"));
        }
    }
    
    public static void $init$(final BaseBlockMixin $this) {
        $this.net$bdew$lib$block$BaseBlockMixin$_setter_$modId_$eq(Misc$.MODULE$.getActiveModId());
        ((IForgeRegistryEntry.Impl)$this).setRegistryName($this.modId(), $this.name());
        ((Block)$this).func_149663_c(new StringBuilder().append((Object)$this.modId()).append((Object)".").append((Object)$this.name()).toString());
    }
}
