// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items.inventory;

import net.minecraftforge.fml.common.Loader;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import scala.collection.Seq;
import scala.Predef$;
import net.bdew.lib.BdLib$;
import net.minecraft.entity.player.EntityPlayer;

public abstract class ItemInventory$class
{
    public static InventoryItemAdapter makeAdaptor(final ItemInventory $this, final EntityPlayer player) {
        return new InventoryItemAdapter(player, player.field_71071_by.field_70461_c, $this.invSize(), $this.invTagName());
    }
    
    @SideOnly(Side.CLIENT)
    public static Object getGui(final ItemInventory $this, final Object te, final EntityPlayer player) {
        final ItemStack stack = player.field_71071_by.func_70448_g();
        final Item func_77973_b = stack.func_77973_b();
        Label_0053: {
            if (func_77973_b == null) {
                if ($this != null) {
                    break Label_0053;
                }
            }
            else if (!func_77973_b.equals($this)) {
                break Label_0053;
            }
            return $this.makeGui($this.makeAdaptor(player), player);
        }
        BdLib$.MODULE$.logWarn("Attempt to open item container GUI without active item (%s)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { $this }));
        return null;
    }
    
    public static Object getContainer(final ItemInventory $this, final Object te, final EntityPlayer player) {
        final ItemStack stack = player.field_71071_by.func_70448_g();
        final Item func_77973_b = stack.func_77973_b();
        Label_0053: {
            if (func_77973_b == null) {
                if ($this != null) {
                    break Label_0053;
                }
            }
            else if (!func_77973_b.equals($this)) {
                break Label_0053;
            }
            return $this.makeContainer($this.makeAdaptor(player), player);
        }
        BdLib$.MODULE$.logWarn("Attempt to open item container GUI without active item by '%s' (%s)", (Seq<Object>)Predef$.MODULE$.genericWrapArray((Object)new Object[] { player.func_70005_c_(), $this }));
        return null;
    }
    
    public static void doOpenGui(final ItemInventory $this, final EntityPlayer player, final World world) {
        player.openGui($this.modObj(), $this.guiId(), world, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
    }
    
    public static void $init$(final ItemInventory $this) {
        $this.net$bdew$lib$items$inventory$ItemInventory$_setter_$modObj_$eq(Loader.instance().activeModContainer().getMod());
    }
}
