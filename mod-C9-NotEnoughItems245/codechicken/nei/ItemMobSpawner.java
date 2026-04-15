// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.nei;

import java.util.HashMap;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.monster.IMob;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import codechicken.nei.network.NEIClientPacketHandler;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.entity.EntityLiving;
import java.util.Map;
import net.minecraft.item.ItemBlock;

public class ItemMobSpawner extends ItemBlock
{
    private static Map<Integer, EntityLiving> entityHashMap;
    private static Map<Integer, String> IDtoNameMap;
    public static int idPig;
    private static boolean loaded;
    private static ItemMobSpawner instance;
    
    public static void register() {
    }
    
    public static void initRender() {
    }
    
    public ItemMobSpawner() {
        super(Blocks.field_150474_ac);
        this.func_77627_a(true);
    }
    
    public static void onBlockPlaced(final World world, final BlockPos pos, final ItemStack stack) {
        if (!NEIClientConfig.hasSMPCounterPart()) {
            return;
        }
        final TileEntityMobSpawner tileentitymobspawner = (TileEntityMobSpawner)world.func_175625_s(pos);
        if (tileentitymobspawner != null) {
            setDefaultTag(stack);
            final String mobtype = ItemMobSpawner.IDtoNameMap.get(stack.func_77952_i());
            if (mobtype != null) {
                NEIClientPacketHandler.sendMobSpawnerID(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), mobtype);
                tileentitymobspawner.func_145881_a().func_190894_a(new ResourceLocation(mobtype));
            }
        }
    }
    
    public void func_77624_a(final ItemStack itemstack, @Nullable final World worldIn, final List<String> list, final ITooltipFlag flag) {
        setDefaultTag(itemstack);
        int meta = itemstack.func_77952_i();
        if (meta == 0) {
            meta = ItemMobSpawner.idPig;
        }
        final Entity e = (Entity)getEntity(meta);
        list.add("§" + ((e instanceof IMob) ? "4" : "3") + ItemMobSpawner.IDtoNameMap.get(meta));
    }
    
    public static EntityLiving getEntity(final int ID) {
        final EntityLiving e = ItemMobSpawner.entityHashMap.get(ID);
        if (e == null) {
            final WorldClient field_71441_e = Minecraft.func_71410_x().field_71441_e;
        }
        return e;
    }
    
    private static void setDefaultTag(final ItemStack itemstack) {
        if (!ItemMobSpawner.IDtoNameMap.containsKey(itemstack.func_77952_i())) {
            itemstack.func_77964_b(ItemMobSpawner.idPig);
        }
    }
    
    public static void loadSpawners(final World world) {
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
        if (!NEIClientConfig.hasSMPCounterPart()) {
            list.add((Object)new ItemStack((Item)this));
        }
        else {
            for (final int i : ItemMobSpawner.IDtoNameMap.keySet()) {
                list.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    static {
        ItemMobSpawner.entityHashMap = new HashMap<Integer, EntityLiving>();
        ItemMobSpawner.IDtoNameMap = new HashMap<Integer, String>();
    }
}
