// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import java.util.List;
import net.minecraft.entity.Entity;
import vazkii.botania.common.Botania;
import java.awt.Color;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.api.brew.IBrewContainer;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.brew.IBrewItem;
import net.minecraft.util.EnumHand;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.recipe.RecipeBrew;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IManaReceiver;

public class TileBrewery extends TileSimpleInventory implements IManaReceiver, ITickable
{
    private static final String TAG_MANA = "mana";
    private static final int CRAFT_EFFECT_EVENT = 0;
    public RecipeBrew recipe;
    int mana;
    int manaLastTick;
    public int signal;
    
    public TileBrewery() {
        this.mana = 0;
        this.manaLastTick = 0;
        this.signal = 0;
    }
    
    public boolean addItem(@Nullable final EntityPlayer player, final ItemStack stack, @Nullable final EnumHand hand) {
        if (this.recipe != null || stack.func_190926_b() || (stack.func_77973_b() instanceof IBrewItem && ((IBrewItem)stack.func_77973_b()).getBrew(stack) != null && ((IBrewItem)stack.func_77973_b()).getBrew(stack) != BotaniaAPI.fallbackBrew) || this.itemHandler.getStackInSlot(0).func_190926_b() != stack.func_77973_b() instanceof IBrewContainer) {
            return false;
        }
        boolean did = false;
        int i = 0;
        while (i < this.getSizeInventory()) {
            if (this.itemHandler.getStackInSlot(i).func_190926_b()) {
                did = true;
                final ItemStack stackToAdd = stack.func_77946_l();
                stackToAdd.func_190920_e(1);
                this.itemHandler.setStackInSlot(i, stackToAdd);
                if (player != null && player.field_71075_bZ.field_75098_d) {
                    break;
                }
                stack.func_190918_g(1);
                if (stack.func_190926_b() && player != null) {
                    player.func_184611_a(hand, ItemStack.field_190927_a);
                    break;
                }
                break;
            }
            else {
                ++i;
            }
        }
        if (did) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
            for (final RecipeBrew recipe : BotaniaAPI.brewRecipes) {
                if (recipe.matches((IItemHandler)this.itemHandler) && !recipe.getOutput(this.itemHandler.getStackInSlot(0)).func_190926_b()) {
                    this.recipe = recipe;
                    this.field_145850_b.func_180501_a(this.field_174879_c, ModBlocks.brewery.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
                }
            }
        }
        return true;
    }
    
    public void func_73660_a() {
        if (this.mana > 0 && this.recipe == null) {
            for (final RecipeBrew recipe : BotaniaAPI.brewRecipes) {
                if (recipe.matches((IItemHandler)this.itemHandler)) {
                    this.recipe = recipe;
                    this.field_145850_b.func_180501_a(this.field_174879_c, ModBlocks.brewery.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.POWERED, (Comparable)true), 3);
                }
            }
            if (this.recipe == null) {
                this.mana = 0;
            }
        }
        this.recieveMana(0);
        if (!this.field_145850_b.field_72995_K && this.recipe == null) {
            final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 1)));
            for (final EntityItem item : items) {
                if (!item.field_70128_L && !item.func_92059_d().func_190926_b()) {
                    final ItemStack stack = item.func_92059_d();
                    this.addItem(null, stack, null);
                }
            }
        }
        if (this.recipe != null) {
            if (!this.recipe.matches((IItemHandler)this.itemHandler)) {
                this.recipe = null;
                this.field_145850_b.func_180501_a(this.field_174879_c, ModBlocks.brewery.func_176223_P(), 3);
            }
            if (this.recipe != null) {
                if (this.mana != this.manaLastTick) {
                    final Color color = new Color(this.recipe.getBrew().getColor(this.itemHandler.getStackInSlot(0)));
                    final float r = color.getRed() / 255.0f;
                    final float g = color.getGreen() / 255.0f;
                    final float b = color.getBlue() / 255.0f;
                    for (int i = 0; i < 5; ++i) {
                        Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.7 - Math.random() * 0.4, this.field_174879_c.func_177956_o() + 0.9 - Math.random() * 0.2, this.field_174879_c.func_177952_p() + 0.7 - Math.random() * 0.4, r, g, b, 0.1f + (float)Math.random() * 0.05f, 0.03f - (float)Math.random() * 0.06f, 0.03f + (float)Math.random() * 0.015f, 0.03f - (float)Math.random() * 0.06f);
                        for (int j = 0; j < 2; ++j) {
                            Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.7 - Math.random() * 0.4, this.field_174879_c.func_177956_o() + 0.9 - Math.random() * 0.2, this.field_174879_c.func_177952_p() + 0.7 - Math.random() * 0.4, 0.2f, 0.2f, 0.2f, 0.1f + (float)Math.random() * 0.2f, 0.03f - (float)Math.random() * 0.06f, 0.03f + (float)Math.random() * 0.015f, 0.03f - (float)Math.random() * 0.06f);
                        }
                    }
                }
                if (this.mana >= this.getManaCost() && !this.field_145850_b.field_72995_K) {
                    final int mana = this.getManaCost();
                    this.recieveMana(-mana);
                    final ItemStack output = this.recipe.getOutput(this.itemHandler.getStackInSlot(0));
                    final EntityItem outputItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, output);
                    this.field_145850_b.func_72838_d((Entity)outputItem);
                    this.field_145850_b.func_175641_c(this.func_174877_v(), ModBlocks.brewery, 0, this.recipe.getBrew().getColor(output));
                    for (int k = 0; k < this.getSizeInventory(); ++k) {
                        this.itemHandler.setStackInSlot(k, ItemStack.field_190927_a);
                    }
                }
            }
        }
        int newSignal = 0;
        if (this.recipe != null) {
            ++newSignal;
        }
        if (newSignal != this.signal) {
            this.signal = newSignal;
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
        }
        this.manaLastTick = this.mana;
    }
    
    public boolean func_145842_c(final int event, final int param) {
        if (event == 0) {
            if (this.field_145850_b.field_72995_K) {
                for (int i = 0; i < 25; ++i) {
                    final Color c = new Color(param);
                    final float r = c.getRed() / 255.0f;
                    final float g = c.getGreen() / 255.0f;
                    final float b = c.getBlue() / 255.0f;
                    Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, this.field_174879_c.func_177956_o() + 1, this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, r, g, b, (float)Math.random() * 2.0f + 0.5f, 10);
                    for (int j = 0; j < 2; ++j) {
                        Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.7 - Math.random() * 0.4, this.field_174879_c.func_177956_o() + 0.9 - Math.random() * 0.2, this.field_174879_c.func_177952_p() + 0.7 - Math.random() * 0.4, 0.2f, 0.2f, 0.2f, 0.1f + (float)Math.random() * 0.2f, 0.05f - (float)Math.random() * 0.1f, 0.05f + (float)Math.random() * 0.03f, 0.05f - (float)Math.random() * 0.1f);
                    }
                }
                this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), ModSounds.potionCreate, SoundCategory.BLOCKS, 1.0f, 1.5f + (float)Math.random() * 0.25f, false);
            }
            return true;
        }
        return super.func_145842_c(event, param);
    }
    
    public int getManaCost() {
        final ItemStack stack = this.itemHandler.getStackInSlot(0);
        if (this.recipe == null || stack.func_190926_b() || !(stack.func_77973_b() instanceof IBrewContainer)) {
            return 0;
        }
        final IBrewContainer container = (IBrewContainer)stack.func_77973_b();
        return container.getManaCost(this.recipe.getBrew(), stack);
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        par1nbtTagCompound.func_74768_a("mana", this.mana);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        this.mana = par1nbtTagCompound.func_74762_e("mana");
    }
    
    @Override
    public int getSizeInventory() {
        return 7;
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileBrewery.INFINITE_EXTENT_AABB;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, false) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
        };
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    @Override
    public boolean isFull() {
        return this.mana >= this.getManaCost();
    }
    
    @Override
    public void recieveMana(final int mana) {
        this.mana = Math.min(this.mana + mana, this.getManaCost());
    }
    
    @Override
    public boolean canRecieveManaFromBursts() {
        return !this.isFull();
    }
    
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final int manaToGet = this.getManaCost();
        if (manaToGet > 0) {
            final int x = res.func_78326_a() / 2 + 20;
            final int y = res.func_78328_b() / 2 - 8;
            if (this.recipe == null) {
                return;
            }
            RenderHelper.renderProgressPie(x, y, this.mana / (float)manaToGet, this.recipe.getOutput(this.itemHandler.getStackInSlot(0)));
        }
    }
}
