// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.mob;

import com.buuz135.industrial.item.addon.FortuneAddonItem;
import com.buuz135.industrial.item.addon.AdultFilterAddonItem;
import com.buuz135.industrial.utils.ItemStackUtils;
import java.util.Iterator;
import net.minecraftforge.common.util.FakePlayer;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.DamageSource;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.entity.EntityAgeable;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraft.entity.EntityLiving;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.FluidStack;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import com.buuz135.industrial.tile.CustomColoredItemHandler;
import net.minecraftforge.fluids.Fluid;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.proxy.FluidsRegistry;
import net.minecraftforge.items.ItemStackHandler;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.api.IAcceptsFortuneAddon;
import com.buuz135.industrial.tile.api.IAcceptsAdultFilter;
import com.buuz135.industrial.tile.WorkingAreaElectricMachine;

public class MobRelocatorTile extends WorkingAreaElectricMachine implements IAcceptsAdultFilter, IAcceptsFortuneAddon
{
    private IFluidTank outExp;
    private ItemStackHandler outItems;
    
    public MobRelocatorTile() {
        super(MobRelocatorTile.class.getName().hashCode());
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.outExp = this.addFluidTank((Fluid)FluidsRegistry.ESSENCE, 8000, EnumDyeColor.LIME, "Experience tank", new BoundingRectangle(50, 25, 18, 54));
        this.outItems = new ItemStackHandler(12) {
            protected void onContentsChanged(final int slot) {
                MobRelocatorTile.this.func_70296_d();
            }
        };
        this.addInventory((IItemHandler)new CustomColoredItemHandler(this.outItems, EnumDyeColor.ORANGE, "Mob drops", 93, 25, 4, 3) {
            public boolean canInsertItem(final int slot, final ItemStack stack) {
                return false;
            }
            
            public boolean canExtractItem(final int slot) {
                return true;
            }
        });
        this.addInventoryToStorage(this.outItems, "mob_relocator_out");
    }
    
    @Override
    public void protectedUpdate() {
        super.protectedUpdate();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        this.func_145831_w().func_72872_a((Class)EntityXPOrb.class, this.getWorkingArea().func_72321_a(2.0, 2.0, 2.0)).stream().filter(entityXPOrb -> !entityXPOrb.field_70128_L).forEach(entityXPOrb -> {
            if (this.outExp.fill(new FluidStack((Fluid)FluidsRegistry.ESSENCE, (int)(entityXPOrb.func_70526_d() * 20 * BlockRegistry.mobRelocatorBlock.getEssenceMultiplier())), false) > 0) {
                this.outExp.fill(new FluidStack((Fluid)FluidsRegistry.ESSENCE, (int)(entityXPOrb.func_70526_d() * 20 * BlockRegistry.mobRelocatorBlock.getEssenceMultiplier())), true);
                entityXPOrb.func_70106_y();
                this.forceSync();
            }
            else if (entityXPOrb.field_70531_b < 4800) {
                entityXPOrb.field_70531_b = 4800;
            }
        });
    }
    
    @Override
    public float work() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return 0.0f;
        }
        final AxisAlignedBB area = this.getWorkingArea();
        final List<EntityLiving> mobs = this.func_145831_w().func_72872_a((Class)EntityLiving.class, area);
        mobs.removeIf(entityLiving -> entityLiving.field_70128_L);
        if (mobs.size() == 0) {
            return 0.0f;
        }
        final FakePlayer player = IndustrialForegoing.getFakePlayer(this.field_145850_b, this.field_174879_c);
        if (this.getFortuneLevel() > 0) {
            final ItemStack stick = new ItemStack(Items.field_151055_y);
            stick.func_77966_a(Enchantments.field_185304_p, this.getFortuneLevel());
            player.func_184611_a(player.func_184600_cs(), stick);
        }
        final AtomicBoolean hasWorked = new AtomicBoolean(false);
        final boolean hasAddon = this.hasAddon();
        mobs.stream().filter(entityLiving -> !hasAddon || !(entityLiving instanceof EntityAgeable) || !entityLiving.func_70631_g_()).forEach(entityLiving -> {
            entityLiving.func_70097_a((DamageSource)new EntityDamageSource("mob_crusher", player) {
                public ITextComponent func_151519_b(final EntityLivingBase entityLivingBaseIn) {
                    return (ITextComponent)new TextComponentTranslation("text.industrialforegoing.chat.crusher_kill", new Object[] { entityLivingBaseIn.func_145748_c_().func_150254_d(), TextFormatting.RESET });
                }
            }, (float)BlockRegistry.mobRelocatorBlock.getDamage());
            hasWorked.set(true);
            return;
        });
        final List<EntityItem> items = this.func_145831_w().func_72872_a((Class)EntityItem.class, area);
        for (final EntityItem item : items) {
            if (!item.func_92059_d().func_190926_b() && !item.field_70128_L) {
                if (ItemHandlerHelper.insertItem((IItemHandler)this.outItems, item.func_92059_d(), true).func_190926_b()) {
                    ItemHandlerHelper.insertItem((IItemHandler)this.outItems, item.func_92059_d(), false);
                    item.func_70106_y();
                }
                else {
                    item.lifespan = 1200;
                }
            }
        }
        player.func_184611_a(player.func_184600_cs(), ItemStack.field_190927_a);
        return hasWorked.get() ? 1.0f : 0.0f;
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.outExp);
    }
    
    @Override
    public boolean hasAddon() {
        return this.hasAddon((Class)AdultFilterAddonItem.class);
    }
    
    @Override
    public int getFortuneLevel() {
        return this.hasAddon((Class)FortuneAddonItem.class) ? ((FortuneAddonItem)this.getAddon((Class)FortuneAddonItem.class)).getLevel(this.getAddonStack((Class)FortuneAddonItem.class)) : 0;
    }
}
