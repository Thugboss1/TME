// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks.tiles;

import com.google.common.base.Predicates;
import net.minecraft.client.resources.I18n;
import vazkii.botania.client.core.helper.RenderHelper;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.items.IItemHandlerModifiable;
import vazkii.botania.common.block.tile.TileAltar;
import java.util.ArrayList;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.BotaniaAPI;
import java.util.Iterator;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.api.mana.spark.ISparkEntity;
import vazkii.botania.api.mana.spark.SparkHelper;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.Botania;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.Item;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.common.item.ModItems;
import net.minecraft.util.EnumHand;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IManaReceiver;
import vazkii.botania.common.block.tile.TileSimpleInventory;

public class TileElvenAltar extends TileSimpleInventory implements IManaReceiver, ITickable, ISparkAttachable
{
    private static final String TAG_MANA = "mana";
    private static final String TAG_MANA_TO_GET = "manaToGet";
    private static final int SET_KEEP_TICKS_EVENT = 0;
    private static final int SET_COOLDOWN_EVENT = 1;
    private static final int CRAFT_EFFECT_EVENT = 2;
    RecipeRuneAltar currentRecipe;
    public int manaToGet;
    int mana;
    int cooldown;
    public int signal;
    List<ItemStack> lastRecipe;
    int recipeKeepTicks;
    
    public TileElvenAltar() {
        this.manaToGet = 0;
        this.mana = 0;
        this.cooldown = 0;
        this.signal = 0;
        this.lastRecipe = null;
        this.recipeKeepTicks = 0;
    }
    
    public boolean addItem(@Nullable final EntityPlayer player, final ItemStack stack, @Nullable final EnumHand hand) {
        if (this.cooldown > 0 || stack.func_77973_b() == ModItems.twigWand || stack.func_77973_b() == ModItems.lexicon) {
            return false;
        }
        if (stack.func_77973_b() == Item.func_150898_a(ModBlocks.livingrock) && stack.func_77952_i() == 0) {
            if (!this.field_145850_b.field_72995_K) {
                final ItemStack toSpawn = (player != null && player.field_71075_bZ.field_75098_d) ? stack.func_77946_l().func_77979_a(1) : stack.func_77979_a(1);
                final EntityItem item = new EntityItem(this.field_145850_b, this.func_174877_v().func_177958_n() + 0.5, (double)(this.func_174877_v().func_177956_o() + 1), this.func_174877_v().func_177952_p() + 0.5, toSpawn);
                item.func_174867_a(40);
                final EntityItem entityItem = item;
                final EntityItem entityItem2 = item;
                final EntityItem entityItem3 = item;
                final double field_70159_w = 0.0;
                entityItem3.field_70179_y = field_70159_w;
                entityItem2.field_70181_x = field_70159_w;
                entityItem.field_70159_w = field_70159_w;
                this.field_145850_b.func_72838_d((Entity)item);
            }
            return true;
        }
        if (this.manaToGet != 0) {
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
                if (player == null || !player.field_71075_bZ.field_75098_d) {
                    stack.func_190918_g(1);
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
        }
        return true;
    }
    
    public boolean func_145842_c(final int id, final int param) {
        switch (id) {
            case 0: {
                this.recipeKeepTicks = param;
                return true;
            }
            case 1: {
                this.cooldown = param;
                return true;
            }
            case 2: {
                if (this.field_145850_b.field_72995_K) {
                    for (int i = 0; i < 25; ++i) {
                        final float red = (float)Math.random();
                        final float green = (float)Math.random();
                        final float blue = (float)Math.random();
                        Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, (double)(this.field_174879_c.func_177956_o() + 1), this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, red, green, blue, (float)Math.random(), 10);
                    }
                    this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), ModSounds.runeAltarCraft, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
                }
                return true;
            }
            default: {
                return super.func_145842_c(id, param);
            }
        }
    }
    
    public void func_73660_a() {
        this.recieveMana(0);
        if (!this.field_145850_b.field_72995_K) {
            if (this.manaToGet == 0) {
                final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)));
                for (final EntityItem item : items) {
                    if (!item.field_70128_L && !item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() != Item.func_150898_a(ModBlocks.livingrock)) {
                        final ItemStack stack = item.func_92059_d();
                        this.addItem(null, stack, null);
                    }
                }
            }
            int newSignal = 0;
            if (this.manaToGet > 0) {
                ++newSignal;
                if (this.mana >= this.manaToGet) {
                    ++newSignal;
                }
            }
            if (newSignal != this.signal) {
                this.signal = newSignal;
                this.field_145850_b.func_175666_e(this.field_174879_c, this.func_145838_q());
            }
            this.updateRecipe();
        }
        else {
            if (this.manaToGet > 0 && this.mana >= this.manaToGet && this.field_145850_b.field_73012_v.nextInt(20) == 0) {
                final Vector3 vec = Vector3.fromTileEntityCenter((TileEntity)this);
                final Vector3 endVec = vec.add(0.0, 2.5, 0.0);
                Botania.proxy.lightningFX(vec, endVec, 2.0f, 38027, 58583);
            }
            if (this.cooldown > 0) {
                Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + Math.random(), this.field_174879_c.func_177956_o() + 0.8, this.field_174879_c.func_177952_p() + Math.random(), 0.2f, 0.2f, 0.2f, 0.2f, -0.025f);
            }
        }
        if (this.cooldown > 0) {
            --this.cooldown;
        }
        if (this.recipeKeepTicks > 0) {
            --this.recipeKeepTicks;
        }
        else {
            this.lastRecipe = null;
        }
        final int avaliable = this.getAvailableSpaceForMana();
        if (avaliable > 0) {
            final ISparkEntity spark = this.getAttachedSpark();
            if (spark != null) {
                for (final ISparkEntity otherSpark : SparkHelper.getSparksAround(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5)) {
                    if (spark == otherSpark) {
                        continue;
                    }
                    if (!(otherSpark.getAttachedTile() instanceof IManaPool)) {
                        continue;
                    }
                    otherSpark.registerTransfer(spark);
                }
            }
        }
    }
    
    public void updateRecipe() {
        final int manaToGet = this.manaToGet;
        Label_0084: {
            if (this.currentRecipe != null) {
                this.manaToGet = this.currentRecipe.getManaUsage();
            }
            else {
                for (final RecipeRuneAltar recipe : BotaniaAPI.runeAltarRecipes) {
                    if (recipe.matches((IItemHandler)this.itemHandler)) {
                        this.manaToGet = recipe.getManaUsage();
                        break Label_0084;
                    }
                }
                this.manaToGet = 0;
            }
        }
        if (manaToGet != this.manaToGet) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.runeAltarStart, SoundCategory.BLOCKS, 1.0f, 1.0f);
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
        }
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
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 400);
    }
    
    public void trySetLastRecipe(final EntityPlayer player) {
        TileAltar.tryToSetLastRecipe(player, (IItemHandlerModifiable)this.itemHandler, (List)this.lastRecipe);
        if (!this.isEmpty()) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
        }
    }
    
    public boolean hasValidRecipe() {
        for (final RecipeRuneAltar recipe : BotaniaAPI.runeAltarRecipes) {
            if (recipe.matches((IItemHandler)this.itemHandler)) {
                return true;
            }
        }
        return false;
    }
    
    public void onWanded(final EntityPlayer player, final ItemStack wand) {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        RecipeRuneAltar recipe = null;
        if (this.currentRecipe != null) {
            recipe = this.currentRecipe;
        }
        else {
            for (final RecipeRuneAltar recipe_ : BotaniaAPI.runeAltarRecipes) {
                if (recipe_.matches((IItemHandler)this.itemHandler)) {
                    recipe = recipe_;
                    break;
                }
            }
        }
        if (this.manaToGet > 0 && this.mana >= this.manaToGet) {
            final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)));
            EntityItem livingrock = null;
            for (final EntityItem item : items) {
                if (!item.field_70128_L && !item.func_92059_d().func_190926_b() && item.func_92059_d().func_77973_b() == Item.func_150898_a(ModBlocks.livingrock)) {
                    livingrock = item;
                    break;
                }
            }
            if (livingrock != null) {
                final int mana = recipe.getManaUsage();
                this.recieveMana(-mana);
                final ItemStack output = recipe.getOutput().func_77946_l();
                final EntityItem outputItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, output);
                this.field_145850_b.func_72838_d((Entity)outputItem);
                this.currentRecipe = null;
                this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, 60);
                this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 2, 0);
                this.saveLastRecipe();
                for (int i = 0; i < this.getSizeInventory(); ++i) {
                    final ItemStack stack = this.itemHandler.getStackInSlot(i);
                    if (!stack.func_190926_b()) {
                        if (stack.func_77973_b() == ModItems.rune && (player == null || !player.field_71075_bZ.field_75098_d)) {
                            final EntityItem outputRune = new EntityItem(this.field_145850_b, this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 1.5, this.func_174877_v().func_177952_p() + 0.5, stack.func_77946_l());
                            this.field_145850_b.func_72838_d((Entity)outputRune);
                        }
                        this.itemHandler.setStackInSlot(i, ItemStack.field_190927_a);
                    }
                }
                livingrock.func_92059_d().func_190918_g(1);
            }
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
    
    public void writePacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.writePacketNBT(par1nbtTagCompound);
        par1nbtTagCompound.func_74768_a("mana", this.mana);
        par1nbtTagCompound.func_74768_a("manaToGet", this.manaToGet);
    }
    
    public void readPacketNBT(final NBTTagCompound par1nbtTagCompound) {
        super.readPacketNBT(par1nbtTagCompound);
        this.mana = par1nbtTagCompound.func_74762_e("mana");
        this.manaToGet = par1nbtTagCompound.func_74762_e("manaToGet");
    }
    
    public int getSizeInventory() {
        return 16;
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileElvenAltar.INFINITE_EXTENT_AABB;
    }
    
    protected TileSimpleInventory.SimpleItemStackHandler createItemHandler() {
        return new TileSimpleInventory.SimpleItemStackHandler(this, false) {
            protected int getStackLimit(final int slot, @Nonnull final ItemStack stack) {
                return 1;
            }
        };
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public boolean isFull() {
        return this.mana >= this.manaToGet;
    }
    
    public boolean canRecieveManaFromBursts() {
        return !this.isFull();
    }
    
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
            for (final RecipeRuneAltar recipe : BotaniaAPI.runeAltarRecipes) {
                if (recipe.matches((IItemHandler)this.itemHandler)) {
                    GlStateManager.func_179147_l();
                    GlStateManager.func_179091_B();
                    GlStateManager.func_179112_b(770, 771);
                    recipe.getOutput();
                    final float progress = this.mana / (float)this.manaToGet;
                    mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
                    GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                    RenderHelper.drawTexturedModalRect(xc + radius + 9, yc - 8, 0.0f, (progress == 1.0f) ? 0 : 22, 8, 22, 15);
                    net.minecraft.client.renderer.RenderHelper.func_74520_c();
                    if (progress == 1.0f) {
                        mc.func_175599_af().func_175042_a(new ItemStack(ModBlocks.livingrock), xc + radius + 16, yc + 8);
                        GlStateManager.func_179109_b(0.0f, 0.0f, 100.0f);
                        mc.func_175599_af().func_175042_a(new ItemStack(ModItems.twigWand), xc + radius + 24, yc + 8);
                        GlStateManager.func_179109_b(0.0f, 0.0f, -100.0f);
                    }
                    RenderHelper.renderProgressPie(xc + radius + 32, yc - 8, progress, recipe.getOutput());
                    net.minecraft.client.renderer.RenderHelper.func_74518_a();
                    if (progress != 1.0f) {
                        continue;
                    }
                    mc.field_71466_p.func_175063_a("+", (float)(xc + radius + 14), (float)(yc + 12), 16777215);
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
        else if (this.recipeKeepTicks > 0) {
            String s = I18n.func_135052_a("botaniamisc.altarRefill0", new Object[0]);
            mc.field_71466_p.func_175063_a(s, (float)(xc - mc.field_71466_p.func_78256_a(s) / 2), (float)(yc + 10), 16777215);
            s = I18n.func_135052_a("botaniamisc.altarRefill1", new Object[0]);
            mc.field_71466_p.func_175063_a(s, (float)(xc - mc.field_71466_p.func_78256_a(s) / 2), (float)(yc + 20), 16777215);
        }
    }
    
    public int getTargetMana() {
        return this.manaToGet;
    }
    
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    public void attachSpark(final ISparkEntity entity) {
    }
    
    public ISparkEntity getAttachedSpark() {
        final List<Entity> sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            return (ISparkEntity)sparks.get(0);
        }
        return null;
    }
    
    public int getAvailableSpaceForMana() {
        return Math.max(0, this.getTargetMana() - this.getCurrentMana());
    }
    
    public boolean areIncomingTranfersDone() {
        return !this.canRecieveManaFromBursts();
    }
    
    public void recieveMana(final int mana) {
        final int p = this.getCurrentMana();
        this.mana = Math.min(this.mana + mana, this.manaToGet);
        if (this.getCurrentMana() != p) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)this);
        }
    }
}
