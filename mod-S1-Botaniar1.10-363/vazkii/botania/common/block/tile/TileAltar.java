// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Items;
import vazkii.botania.client.core.helper.RenderHelper;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.NetworkManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import vazkii.botania.common.Botania;
import java.awt.Color;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayerMP;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraftforge.items.IItemHandlerModifiable;
import vazkii.botania.common.block.ModBlocks;
import java.util.ArrayList;
import net.minecraft.item.ItemBlock;
import vazkii.botania.api.recipe.IFlowerComponent;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.recipe.RecipePetals;
import vazkii.botania.api.BotaniaAPI;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import vazkii.botania.api.state.enums.AltarVariant;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.regex.Pattern;
import net.minecraft.util.ITickable;
import vazkii.botania.api.item.IPetalApothecary;

public class TileAltar extends TileSimpleInventory implements IPetalApothecary, ITickable
{
    private static final Pattern SEED_PATTERN;
    private static final int SET_KEEP_TICKS_EVENT = 0;
    private static final int CRAFT_EFFECT_EVENT = 1;
    public static final String TAG_HAS_WATER = "hasWater";
    public static final String TAG_HAS_LAVA = "hasLava";
    public static final String TAG_IS_MOSSY = "isMossy";
    private static final String ITEM_TAG_APOTHECARY_SPAWNED = "ApothecarySpawned";
    public boolean hasWater;
    public boolean hasLava;
    public boolean isMossy;
    List<ItemStack> lastRecipe;
    int recipeKeepTicks;
    
    public TileAltar() {
        this.hasWater = false;
        this.hasLava = false;
        this.isMossy = false;
        this.lastRecipe = null;
        this.recipeKeepTicks = 0;
    }
    
    public boolean collideEntityItem(final EntityItem item) {
        final ItemStack stack = item.func_92059_d();
        if (this.field_145850_b.field_72995_K || stack.func_190926_b() || item.field_70128_L) {
            return false;
        }
        if (!this.isMossy && this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.ALTAR_VARIANT) == AltarVariant.DEFAULT && stack.func_77973_b() == Item.func_150898_a(Blocks.field_150395_bd)) {
            this.isMossy = true;
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
            stack.func_190918_g(1);
            return true;
        }
        final boolean hasFluidCapability = stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (!this.hasWater() && !this.hasLava()) {
            if (hasFluidCapability) {
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)stack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                final FluidStack drainWater = fluidHandler.drain(new FluidStack(FluidRegistry.WATER, 1000), false);
                final FluidStack drainLava = fluidHandler.drain(new FluidStack(FluidRegistry.LAVA, 1000), false);
                if (drainWater != null && drainWater.getFluid() == FluidRegistry.WATER && drainWater.amount == 1000) {
                    this.setWater(true);
                    this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
                    fluidHandler.drain(new FluidStack(FluidRegistry.WATER, 1000), true);
                    item.func_92058_a(fluidHandler.getContainer());
                    return true;
                }
                if (drainLava != null && drainLava.getFluid() == FluidRegistry.LAVA && drainLava.amount == 1000) {
                    this.setLava(true);
                    this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
                    fluidHandler.drain(new FluidStack(FluidRegistry.LAVA, 1000), true);
                    item.func_92058_a(fluidHandler.getContainer());
                    return true;
                }
            }
            return false;
        }
        if (this.hasLava()) {
            item.func_70015_d(100);
            return true;
        }
        if (TileAltar.SEED_PATTERN.matcher(stack.func_77977_a()).find()) {
            for (final RecipePetals recipe : BotaniaAPI.petalRecipes) {
                if (recipe.matches((IItemHandler)this.itemHandler)) {
                    this.saveLastRecipe();
                    for (int i = 0; i < this.getSizeInventory(); ++i) {
                        this.itemHandler.setStackInSlot(i, ItemStack.field_190927_a);
                    }
                    stack.func_190918_g(1);
                    final ItemStack output = recipe.getOutput().func_77946_l();
                    final EntityItem outputItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, output);
                    outputItem.func_184211_a("ApothecarySpawned");
                    this.field_145850_b.func_72838_d((Entity)outputItem);
                    this.setWater(false);
                    this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
                    this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, 0);
                    return true;
                }
            }
        }
        else if (!hasFluidCapability && !item.func_184216_O().contains("ApothecarySpawned")) {
            if (!this.itemHandler.getStackInSlot(this.getSizeInventory() - 1).func_190926_b()) {
                return false;
            }
            for (int j = 0; j < this.getSizeInventory(); ++j) {
                if (this.itemHandler.getStackInSlot(j).func_190926_b()) {
                    this.itemHandler.setStackInSlot(j, stack.func_77979_a(1));
                    this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187547_bF, SoundCategory.BLOCKS, 0.1f, 10.0f);
                    return true;
                }
            }
        }
        return false;
    }
    
    private IFlowerComponent getFlowerComponent(final ItemStack stack) {
        IFlowerComponent c = null;
        if (stack.func_77973_b() instanceof IFlowerComponent) {
            c = (IFlowerComponent)stack.func_77973_b();
        }
        else if (stack.func_77973_b() instanceof ItemBlock && ((ItemBlock)stack.func_77973_b()).func_179223_d() instanceof IFlowerComponent) {
            c = (IFlowerComponent)((ItemBlock)stack.func_77973_b()).func_179223_d();
        }
        return c;
    }
    
    public void saveLastRecipe() {
        this.lastRecipe = new ArrayList<ItemStack>();
        for (int i = 0; i < this.getSizeInventory(); ++i) {
            final ItemStack stack = this.itemHandler.getStackInSlot(i);
            if (stack.func_190926_b()) {
                break;
            }
            this.lastRecipe.add(stack.func_77946_l());
        }
        this.recipeKeepTicks = 400;
        this.field_145850_b.func_175641_c(this.func_174877_v(), ModBlocks.altar, 0, 400);
    }
    
    public void trySetLastRecipe(final EntityPlayer player) {
        tryToSetLastRecipe(player, (IItemHandlerModifiable)this.itemHandler, this.lastRecipe);
        if (!this.isEmpty()) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
        }
    }
    
    public static void tryToSetLastRecipe(final EntityPlayer player, final IItemHandlerModifiable inv, final List<ItemStack> lastRecipe) {
        if (lastRecipe == null || lastRecipe.isEmpty() || player.field_70170_p.field_72995_K) {
            return;
        }
        int index = 0;
        boolean didAny = false;
        for (final ItemStack stack : lastRecipe) {
            if (stack.func_190926_b()) {
                continue;
            }
            for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack pstack = player.field_71071_by.func_70301_a(i);
                if (!pstack.func_190926_b() && pstack.func_77969_a(stack) && ItemStack.func_77970_a(stack, pstack)) {
                    inv.setStackInSlot(index, pstack.func_77979_a(1));
                    didAny = true;
                    ++index;
                    break;
                }
            }
        }
        if (didAny) {
            player.field_70170_p.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187547_bF, SoundCategory.BLOCKS, 0.1f, 10.0f);
            final EntityPlayerMP mp = (EntityPlayerMP)player;
            mp.field_71069_bz.func_75142_b();
        }
    }
    
    public boolean isEmpty() {
        for (int i = 0; i < this.getSizeInventory(); ++i) {
            if (!this.itemHandler.getStackInSlot(i).func_190926_b()) {
                return false;
            }
        }
        return true;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c.func_177963_a(0.0, 1.25, 0.0), this.field_174879_c.func_177963_a(1.0, 2.0, 1.0)));
            boolean didChange = false;
            for (final EntityItem item : items) {
                didChange = (this.collideEntityItem(item) || didChange);
            }
            if (didChange) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
            }
        }
        else {
            for (int i = 0; i < this.getSizeInventory(); ++i) {
                final ItemStack stackAt = this.itemHandler.getStackInSlot(i);
                if (stackAt.func_190926_b()) {
                    break;
                }
                if (Math.random() >= 0.97) {
                    final IFlowerComponent comp = this.getFlowerComponent(stackAt);
                    final Color color = new Color((comp == null) ? 8947848 : comp.getParticleColor(stackAt));
                    final float red = color.getRed() / 255.0f;
                    final float green = color.getGreen() / 255.0f;
                    final float blue = color.getBlue() / 255.0f;
                    if (Math.random() >= 0.75) {
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, SoundEvents.field_187547_bF, SoundCategory.BLOCKS, 0.1f, 10.0f);
                    }
                    Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, this.field_174879_c.func_177956_o() + 1.2, this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, red, green, blue, (float)Math.random(), 10);
                }
            }
            if (this.hasLava()) {
                this.isMossy = false;
                this.field_145850_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, 0.0, 0.05, 0.0, new int[0]);
                if (Math.random() > 0.9) {
                    this.field_145850_b.func_175688_a(EnumParticleTypes.LAVA, this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, 0.0, 0.01, 0.0, new int[0]);
                }
            }
        }
        if (this.recipeKeepTicks > 0) {
            --this.recipeKeepTicks;
        }
        else {
            this.lastRecipe = null;
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        super.writePacketNBT(cmp);
        cmp.func_74757_a("hasWater", this.hasWater());
        cmp.func_74757_a("hasLava", this.hasLava());
        cmp.func_74757_a("isMossy", this.isMossy);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        super.readPacketNBT(cmp);
        this.hasWater = cmp.func_74767_n("hasWater");
        this.hasLava = cmp.func_74767_n("hasLava");
        this.isMossy = cmp.func_74767_n("isMossy");
    }
    
    public void onDataPacket(final NetworkManager manager, final SPacketUpdateTileEntity packet) {
        final boolean lastMossy = this.isMossy;
        super.onDataPacket(manager, packet);
        if (this.isMossy != lastMossy) {
            this.field_145850_b.func_175704_b(this.field_174879_c, this.field_174879_c);
        }
    }
    
    public boolean func_145842_c(final int id, final int param) {
        switch (id) {
            case 0: {
                this.recipeKeepTicks = param;
                return true;
            }
            case 1: {
                if (this.field_145850_b.field_72995_K) {
                    for (int i = 0; i < 25; ++i) {
                        final float red = (float)Math.random();
                        final float green = (float)Math.random();
                        final float blue = (float)Math.random();
                        Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, this.field_174879_c.func_177956_o() + 1, this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, red, green, blue, (float)Math.random(), 10);
                    }
                    this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), ModSounds.altarCraft, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
                }
                return true;
            }
            default: {
                return super.func_145842_c(id, param);
            }
        }
    }
    
    @Override
    public int getSizeInventory() {
        return 16;
    }
    
    @Override
    protected SimpleItemStackHandler createItemHandler() {
        return new SimpleItemStackHandler(this, false) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
        };
    }
    
    @Override
    public void setWater(final boolean water) {
        this.hasWater = water;
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    public void setLava(final boolean lava) {
        this.hasLava = lava;
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    @Override
    public boolean hasWater() {
        return this.hasWater;
    }
    
    public boolean hasLava() {
        return this.hasLava;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final int xc = res.func_78326_a() / 2;
        final int yc = res.func_78328_b() / 2;
        float angle = -90.0f;
        final int radius = 24;
        int amt = 0;
        for (int i = 0; i < this.getSizeInventory() && !this.itemHandler.getStackInSlot(i).func_190926_b(); ++i) {
            ++amt;
        }
        if (amt > 0) {
            final float anglePer = 360.0f / amt;
            for (final RecipePetals recipe : BotaniaAPI.petalRecipes) {
                if (recipe.matches((IItemHandler)this.itemHandler)) {
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
                    RenderHelper.drawTexturedModalRect(xc + radius + 9, yc - 8, 0.0f, 0, 8, 22, 15);
                    final ItemStack stack = recipe.getOutput();
                    net.minecraft.client.renderer.RenderHelper.func_74520_c();
                    mc.func_175599_af().func_175042_a(stack, xc + radius + 32, yc - 8);
                    mc.func_175599_af().func_175042_a(new ItemStack(Items.field_151014_N), xc + radius + 16, yc + 6);
                    net.minecraft.client.renderer.RenderHelper.func_74518_a();
                    mc.field_71466_p.func_175063_a("+", (float)(xc + radius + 14), (float)(yc + 10), 16777215);
                }
            }
            net.minecraft.client.renderer.RenderHelper.func_74520_c();
            for (int j = 0; j < amt; ++j) {
                final double xPos = xc + Math.cos(angle * 3.141592653589793 / 180.0) * radius - 8.0;
                final double yPos = yc + Math.sin(angle * 3.141592653589793 / 180.0) * radius - 8.0;
                GlStateManager.func_179137_b(xPos, yPos, 0.0);
                mc.func_175599_af().func_175042_a(this.itemHandler.getStackInSlot(j), 0, 0);
                GlStateManager.func_179137_b(-xPos, -yPos, 0.0);
                angle += anglePer;
            }
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
        }
        else if (this.recipeKeepTicks > 0 && this.hasWater) {
            String s = I18n.func_135052_a("botaniamisc.altarRefill0", new Object[0]);
            mc.field_71466_p.func_175063_a(s, (float)(xc - mc.field_71466_p.func_78256_a(s) / 2), (float)(yc + 10), 16777215);
            s = I18n.func_135052_a("botaniamisc.altarRefill1", new Object[0]);
            mc.field_71466_p.func_175063_a(s, (float)(xc - mc.field_71466_p.func_78256_a(s) / 2), (float)(yc + 20), 16777215);
        }
    }
    
    static {
        SEED_PATTERN = Pattern.compile("(?:(?:(?:[A-Z-_.:]|^)seed)|(?:(?:[a-z-_.:]|^)Seed))(?:[sA-Z-_.:]|$)");
    }
}
