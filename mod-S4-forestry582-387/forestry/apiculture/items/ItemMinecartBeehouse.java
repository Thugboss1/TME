// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.dispenser.IBlockSource;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.IModelManager;
import net.minecraft.item.Item;
import forestry.apiculture.entities.EntityMinecartBeeHousingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.Entity;
import forestry.apiculture.entities.EntityMinecartApiary;
import forestry.apiculture.entities.EntityMinecartBeehouse;
import net.minecraft.block.BlockRailBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.BlockDispenser;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.dispenser.IBehaviorDispenseItem;
import forestry.api.core.IItemModelRegister;
import net.minecraft.item.ItemMinecart;

public class ItemMinecartBeehouse extends ItemMinecart implements IItemModelRegister
{
    private final String[] definition;
    private static final IBehaviorDispenseItem dispenserMinecartBehavior;
    
    public ItemMinecartBeehouse() {
        super(EntityMinecart.Type.CHEST);
        this.definition = new String[] { "cart.beehouse", "cart.apiary" };
        this.func_77656_e(0);
        this.func_77627_a(true);
        BlockDispenser.field_149943_a.func_82595_a((Object)this, (Object)ItemMinecartBeehouse.dispenserMinecartBehavior);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!BlockRailBase.func_176563_d(worldIn.func_180495_p(pos))) {
            return EnumActionResult.PASS;
        }
        final ItemStack stack = player.func_184586_b(hand);
        if (!worldIn.field_72995_K) {
            EntityMinecartBeeHousingBase entityMinecart;
            if (stack.func_77952_i() == 0) {
                entityMinecart = new EntityMinecartBeehouse(worldIn, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f);
            }
            else {
                entityMinecart = new EntityMinecartApiary(worldIn, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f);
            }
            entityMinecart.getOwnerHandler().setOwner(player.func_146103_bH());
            if (stack.func_82837_s()) {
                entityMinecart.func_96094_a(stack.func_82833_r());
            }
            worldIn.func_72838_d((Entity)entityMinecart);
        }
        stack.func_190918_g(1);
        return EnumActionResult.SUCCESS;
    }
    
    public String func_77667_c(final ItemStack stack) {
        if (stack.func_77952_i() >= this.definition.length || stack.func_77952_i() < 0) {
            return "item.forestry.unknown";
        }
        return "item.for." + this.definition[stack.func_77952_i()];
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModel(final Item item, final IModelManager manager) {
        for (int i = 0; i < this.definition.length; ++i) {
            manager.registerItemModel(item, i, this.definition[i]);
        }
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < this.definition.length; ++i) {
                subItems.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    public ItemStack getBeeHouseMinecart() {
        return new ItemStack((Item)this, 1, 0);
    }
    
    public ItemStack getApiaryMinecart() {
        return new ItemStack((Item)this, 1, 1);
    }
    
    static {
        dispenserMinecartBehavior = ((source, stack) -> stack);
    }
}
