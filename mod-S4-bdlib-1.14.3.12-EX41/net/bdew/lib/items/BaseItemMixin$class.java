// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items;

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

public abstract class BaseItemMixin$class
{
    @SideOnly(Side.CLIENT)
    public static void registerItemModels(final BaseItemMixin $this) {
        ModelLoader.setCustomModelResourceLocation((Item)$this, 0, new ModelResourceLocation(((IForgeRegistryEntry.Impl)$this).getRegistryName(), "inventory"));
        if (Client$.MODULE$.minecraft().func_175599_af() != null) {
            BdLib$.MODULE$.logDebug(new StringBuilder().append((Object)"Registering late item model for ").append((Object)((IForgeRegistryEntry.Impl)$this).getRegistryName()).toString(), (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[0]));
            Client$.MODULE$.minecraft().func_175599_af().func_175037_a().func_178086_a((Item)$this, 0, new ModelResourceLocation(((IForgeRegistryEntry.Impl)$this).getRegistryName(), "inventory"));
        }
    }
    
    public static void $init$(final BaseItemMixin $this) {
        $this.net$bdew$lib$items$BaseItemMixin$_setter_$modId_$eq(Misc$.MODULE$.getActiveModId());
        ((Item)$this).func_77655_b(new StringBuilder().append((Object)$this.modId()).append((Object)".").append((Object)$this.name()).toString());
        ((IForgeRegistryEntry.Impl)$this).setRegistryName($this.modId(), $this.name());
    }
}
