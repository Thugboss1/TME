// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.misc;

import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import appeng.entity.EntityGrowingCrystal;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.core.localization.ButtonToolTips;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import java.util.Optional;
import appeng.api.definitions.IMaterials;
import net.minecraft.nbt.NBTTagCompound;
import appeng.util.Platform;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import appeng.api.AEApi;
import appeng.api.recipes.ResolverResult;
import appeng.api.implementations.items.IGrowableCrystal;
import appeng.items.AEBaseItem;

public class ItemCrystalSeed extends AEBaseItem implements IGrowableCrystal
{
    static final int LEVEL_OFFSET = 200;
    static final int SINGLE_OFFSET = 600;
    public static final int CERTUS = 0;
    public static final int NETHER = 600;
    public static final int FLUIX = 1200;
    public static final int FINAL_STAGE = 1800;
    
    public ItemCrystalSeed() {
        this.func_77627_a(true);
    }
    
    @Nullable
    public static ResolverResult getResolver(final int certus2) {
        return AEApi.instance().definitions().items().crystalSeed().maybeStack(1).map(crystalSeedStack -> {
            crystalSeedStack.func_77964_b(certus2);
            crystalSeedStack = newStyle(crystalSeedStack);
            final String itemName = crystalSeedStack.func_77973_b().getRegistryName().func_110623_a();
            return new ResolverResult(itemName, crystalSeedStack.func_77952_i(), crystalSeedStack.func_77978_p());
        }).orElse(null);
    }
    
    private static ItemStack newStyle(final ItemStack itemStack) {
        getProgress(itemStack);
        return itemStack;
    }
    
    static int getProgress(final ItemStack is) {
        if (is.func_77942_o()) {
            return is.func_77978_p().func_74762_e("progress");
        }
        final NBTTagCompound comp = Platform.openNbtData(is);
        final int progress;
        comp.func_74768_a("progress", progress = is.func_77952_i());
        is.func_77964_b(is.func_77952_i() / 600 * 600);
        return progress;
    }
    
    @Nullable
    @Override
    public ItemStack triggerGrowth(final ItemStack is) {
        final int newDamage = getProgress(is) + 1;
        final IMaterials materials = AEApi.instance().definitions().materials();
        final int size = is.func_190916_E();
        if (newDamage == 600) {
            final Optional<ItemStack> quartzStack = materials.purifiedCertusQuartzCrystal().maybeStack(size);
            if (quartzStack.isPresent()) {
                return quartzStack.get();
            }
        }
        if (newDamage == 1200) {
            final Optional<ItemStack> quartzStack = materials.purifiedNetherQuartzCrystal().maybeStack(size);
            if (quartzStack.isPresent()) {
                return quartzStack.get();
            }
        }
        if (newDamage == 1800) {
            final Optional<ItemStack> quartzStack = materials.purifiedFluixCrystal().maybeStack(size);
            if (quartzStack.isPresent()) {
                return quartzStack.get();
            }
        }
        if (newDamage > 1800) {
            return ItemStack.field_190927_a;
        }
        this.setProgress(is, newDamage);
        return is;
    }
    
    private void setProgress(final ItemStack is, final int newDamage) {
        final NBTTagCompound comp = Platform.openNbtData(is);
        comp.func_74768_a("progress", newDamage);
        is.func_77964_b(is.func_77952_i() / 200 * 200);
    }
    
    @Override
    public float getMultiplier(final Block blk, final Material mat) {
        return 0.5f;
    }
    
    @SideOnly(Side.CLIENT)
    public void addCheckedInformation(final ItemStack stack, final World world, final List<String> lines, final ITooltipFlag advancedTooltips) {
        lines.add(ButtonToolTips.DoesntDespawn.getLocal());
        final int progress = getProgress(stack) % 600;
        lines.add(Math.floor(progress / 6.0f) + "%");
        super.addCheckedInformation(stack, world, lines, advancedTooltips);
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return Integer.MAX_VALUE;
    }
    
    public String func_77667_c(final ItemStack is) {
        final int damage = getProgress(is);
        if (damage < 600) {
            return this.func_77658_a() + ".certus";
        }
        if (damage < 1200) {
            return this.func_77658_a() + ".nether";
        }
        if (damage < 1800) {
            return this.func_77658_a() + ".fluix";
        }
        return this.func_77658_a();
    }
    
    public boolean func_77645_m() {
        return false;
    }
    
    public boolean isDamaged(final ItemStack stack) {
        return false;
    }
    
    public int getMaxDamage(final ItemStack stack) {
        return 1800;
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        final EntityGrowingCrystal egc = new EntityGrowingCrystal(world, location.field_70165_t, location.field_70163_u, location.field_70161_v, itemstack);
        egc.field_70159_w = location.field_70159_w;
        egc.field_70181_x = location.field_70181_x;
        egc.field_70179_y = location.field_70179_y;
        egc.func_174867_a(40);
        return (Entity)egc;
    }
    
    @Override
    protected void getCheckedSubItems(final CreativeTabs creativeTab, final NonNullList<ItemStack> itemStacks) {
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 0)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 600)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 1200)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 200)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 800)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 1400)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 400)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 1000)));
        itemStacks.add((Object)newStyle(new ItemStack((Item)this, 1, 1600)));
    }
}
