// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile.mana;

import com.google.common.base.Predicates;
import vazkii.botania.api.mana.spark.ISparkEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.common.item.ItemManaTablet;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import vazkii.botania.api.state.enums.PoolVariant;
import vazkii.botania.common.core.helper.Vector3;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.Botania;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.entity.Entity;
import vazkii.botania.api.item.IManaDissolvable;
import net.minecraft.entity.item.EntityItem;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.BotaniaAPI;
import java.util.ArrayList;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.mana.ManaNetworkEvent;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.EnumDyeColor;
import java.awt.Color;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IThrottledPacket;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IKeyLocked;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.common.block.tile.TileMod;

public class TilePool extends TileMod implements IManaPool, IKeyLocked, ISparkAttachable, IThrottledPacket, ITickable
{
    public static final Color PARTICLE_COLOR;
    public static final int MAX_MANA = 1000000;
    public static final int MAX_MANA_DILLUTED = 10000;
    private static final String TAG_MANA = "mana";
    private static final String TAG_KNOWN_MANA = "knownMana";
    private static final String TAG_OUTPUTTING = "outputting";
    private static final String TAG_COLOR = "color";
    private static final String TAG_MANA_CAP = "manaCap";
    private static final String TAG_CAN_ACCEPT = "canAccept";
    private static final String TAG_CAN_SPARE = "canSpare";
    private static final String TAG_FRAGILE = "fragile";
    private static final String TAG_INPUT_KEY = "inputKey";
    private static final String TAG_OUTPUT_KEY = "outputKey";
    private static final int CRAFT_EFFECT_EVENT = 0;
    private static final int CHARGE_EFFECT_EVENT = 1;
    private boolean outputting;
    public EnumDyeColor color;
    int mana;
    private int knownMana;
    public int manaCap;
    private int soundTicks;
    private boolean canAccept;
    private boolean canSpare;
    public boolean fragile;
    boolean isDoingTransfer;
    int ticksDoingTransfer;
    private String inputKey;
    private final String outputKey = "";
    private int ticks;
    private boolean sendPacket;
    
    public TilePool() {
        this.outputting = false;
        this.color = EnumDyeColor.WHITE;
        this.knownMana = -1;
        this.manaCap = -1;
        this.soundTicks = 0;
        this.canAccept = true;
        this.canSpare = true;
        this.fragile = false;
        this.isDoingTransfer = false;
        this.ticksDoingTransfer = 0;
        this.inputKey = "";
        this.ticks = 0;
        this.sendPacket = false;
    }
    
    @Override
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c() || (oldState.func_177230_c() != ModBlocks.pool || newState.func_177230_c() != ModBlocks.pool) || oldState.func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) != newState.func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT);
    }
    
    public boolean isFull() {
        final Block blockBelow = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c();
        return blockBelow != ModBlocks.manaVoid && this.getCurrentMana() >= this.manaCap;
    }
    
    public void recieveMana(final int mana) {
        final int old = this.mana;
        this.mana = Math.max(0, Math.min(this.getCurrentMana() + mana, this.manaCap));
        if (old != this.mana) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
            this.markDispatchable();
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        ManaNetworkEvent.removePool(this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        ManaNetworkEvent.removePool(this);
    }
    
    public static int calculateComparatorLevel(final int mana, final int max) {
        int val = (int)(mana / (double)max * 15.0);
        if (mana > 0) {
            val = Math.max(val, 1);
        }
        return val;
    }
    
    public static RecipeManaInfusion getMatchingRecipe(@Nonnull final ItemStack stack, @Nonnull final IBlockState state) {
        final List<RecipeManaInfusion> matchingNonCatRecipes = new ArrayList<RecipeManaInfusion>();
        final List<RecipeManaInfusion> matchingCatRecipes = new ArrayList<RecipeManaInfusion>();
        for (final RecipeManaInfusion recipe : BotaniaAPI.manaInfusionRecipes) {
            if (recipe.matches(stack)) {
                if (recipe.getCatalyst() == null) {
                    matchingNonCatRecipes.add(recipe);
                }
                else {
                    if (recipe.getCatalyst() != state) {
                        continue;
                    }
                    matchingCatRecipes.add(recipe);
                }
            }
        }
        return matchingCatRecipes.isEmpty() ? (matchingNonCatRecipes.isEmpty() ? null : matchingNonCatRecipes.get(0)) : matchingCatRecipes.get(0);
    }
    
    public boolean collideEntityItem(final EntityItem item) {
        if (this.field_145850_b.field_72995_K || item.field_70128_L || item.func_92059_d().func_190926_b()) {
            return false;
        }
        final ItemStack stack = item.func_92059_d();
        if (stack.func_77973_b() instanceof IManaDissolvable) {
            ((IManaDissolvable)stack.func_77973_b()).onDissolveTick(this, stack, item);
        }
        if (item.field_70292_b > 100 && item.field_70292_b < 130) {
            return false;
        }
        final RecipeManaInfusion recipe = getMatchingRecipe(stack, this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()));
        if (recipe != null) {
            final int mana = recipe.getManaToConsume();
            if (this.getCurrentMana() >= mana) {
                this.recieveMana(-mana);
                stack.func_190918_g(1);
                final ItemStack output = recipe.getOutput().func_77946_l();
                final EntityItem outputItem = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, output);
                outputItem.field_70292_b = 105;
                this.field_145850_b.func_72838_d((Entity)outputItem);
                this.craftingFanciness();
                return true;
            }
        }
        return false;
    }
    
    private void craftingFanciness() {
        if (this.soundTicks == 0) {
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.manaPoolCraft, SoundCategory.BLOCKS, 0.4f, 4.0f);
            this.soundTicks = 6;
        }
        this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 0, 0);
    }
    
    public boolean func_145842_c(final int event, final int param) {
        switch (event) {
            case 0: {
                if (this.field_145850_b.field_72995_K) {
                    for (int i = 0; i < 25; ++i) {
                        final float red = (float)Math.random();
                        final float green = (float)Math.random();
                        final float blue = (float)Math.random();
                        Botania.proxy.sparkleFX(this.field_174879_c.func_177958_n() + 0.5 + Math.random() * 0.4 - 0.2, this.field_174879_c.func_177956_o() + 0.75, this.field_174879_c.func_177952_p() + 0.5 + Math.random() * 0.4 - 0.2, red, green, blue, (float)Math.random(), 10);
                    }
                }
                return true;
            }
            case 1: {
                if (this.field_145850_b.field_72995_K && ConfigHandler.chargingAnimationEnabled) {
                    final boolean outputting = param == 1;
                    final Vector3 itemVec = Vector3.fromBlockPos(this.field_174879_c).add(0.5, 0.5 + Math.random() * 0.3, 0.5);
                    final Vector3 tileVec = Vector3.fromBlockPos(this.field_174879_c).add(0.2 + Math.random() * 0.6, 0.0, 0.2 + Math.random() * 0.6);
                    Botania.proxy.lightningFX(outputting ? tileVec : itemVec, outputting ? itemVec : tileVec, 80.0f, this.field_145850_b.field_73012_v.nextLong(), 1140881820, 1140901631);
                }
                return true;
            }
            default: {
                return super.func_145842_c(event, param);
            }
        }
    }
    
    public void func_73660_a() {
        if (this.manaCap == -1) {
            this.manaCap = ((this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) == PoolVariant.DILUTED) ? 10000 : 1000000);
        }
        if (!ManaNetworkHandler.instance.isPoolIn(this) && !this.func_145837_r()) {
            ManaNetworkEvent.addPool(this);
        }
        if (this.field_145850_b.field_72995_K) {
            final double particleChance = 1.0 - this.getCurrentMana() / (double)this.manaCap * 0.1;
            if (Math.random() > particleChance) {
                Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.3 + Math.random() * 0.5, this.field_174879_c.func_177956_o() + 0.6 + Math.random() * 0.25, this.field_174879_c.func_177952_p() + Math.random(), TilePool.PARTICLE_COLOR.getRed() / 255.0f, TilePool.PARTICLE_COLOR.getGreen() / 255.0f, TilePool.PARTICLE_COLOR.getBlue() / 255.0f, (float)Math.random() / 3.0f, (float)(-Math.random()) / 25.0f, 2.0f);
            }
            return;
        }
        final boolean wasDoingTransfer = this.isDoingTransfer;
        this.isDoingTransfer = false;
        if (this.soundTicks > 0) {
            --this.soundTicks;
        }
        if (this.sendPacket && this.ticks % 10 == 0) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            this.sendPacket = false;
        }
        final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB(this.field_174879_c, this.field_174879_c.func_177982_a(1, 1, 1)));
        for (final EntityItem item : items) {
            if (item.field_70128_L) {
                continue;
            }
            final ItemStack stack = item.func_92059_d();
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IManaItem)) {
                continue;
            }
            final IManaItem mana = (IManaItem)stack.func_77973_b();
            if ((!this.outputting || !mana.canReceiveManaFromPool(stack, this)) && (this.outputting || !mana.canExportManaToPool(stack, this))) {
                continue;
            }
            boolean didSomething = false;
            int bellowCount = 0;
            if (this.outputting) {
                for (final EnumFacing dir : EnumFacing.field_176754_o) {
                    final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(dir));
                    if (tile != null && tile instanceof TileBellows && ((TileBellows)tile).getLinkedTile() == this) {
                        ++bellowCount;
                    }
                }
            }
            final int transfRate = 1000 * (bellowCount + 1);
            if (this.outputting) {
                if (this.canSpare) {
                    if (this.getCurrentMana() > 0 && mana.getMana(stack) < mana.getMaxMana(stack)) {
                        didSomething = true;
                    }
                    final int manaVal = Math.min(transfRate, Math.min(this.getCurrentMana(), mana.getMaxMana(stack) - mana.getMana(stack)));
                    mana.addMana(stack, manaVal);
                    this.recieveMana(-manaVal);
                }
            }
            else if (this.canAccept) {
                if (mana.getMana(stack) > 0 && !this.isFull()) {
                    didSomething = true;
                }
                final int manaVal = Math.min(transfRate, Math.min(this.manaCap - this.getCurrentMana(), mana.getMana(stack)));
                mana.addMana(stack, -manaVal);
                this.recieveMana(manaVal);
            }
            if (!didSomething) {
                continue;
            }
            if (ConfigHandler.chargingAnimationEnabled && this.field_145850_b.field_73012_v.nextInt(20) == 0) {
                this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, (int)(this.outputting ? 1 : 0));
            }
            this.isDoingTransfer = this.outputting;
        }
        if (this.isDoingTransfer) {
            ++this.ticksDoingTransfer;
        }
        else {
            this.ticksDoingTransfer = 0;
            if (wasDoingTransfer) {
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this);
            }
        }
        ++this.ticks;
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74757_a("outputting", this.outputting);
        cmp.func_74768_a("color", this.color.func_176765_a());
        cmp.func_74768_a("manaCap", this.manaCap);
        cmp.func_74757_a("canAccept", this.canAccept);
        cmp.func_74757_a("canSpare", this.canSpare);
        cmp.func_74757_a("fragile", this.fragile);
        cmp.func_74778_a("inputKey", this.inputKey);
        cmp.func_74778_a("outputKey", "");
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.outputting = cmp.func_74767_n("outputting");
        this.color = EnumDyeColor.func_176764_b(cmp.func_74762_e("color"));
        if (cmp.func_74764_b("manaCap")) {
            this.manaCap = cmp.func_74762_e("manaCap");
        }
        if (cmp.func_74764_b("canAccept")) {
            this.canAccept = cmp.func_74767_n("canAccept");
        }
        if (cmp.func_74764_b("canSpare")) {
            this.canSpare = cmp.func_74767_n("canSpare");
        }
        this.fragile = cmp.func_74767_n("fragile");
        if (cmp.func_74764_b("inputKey")) {
            this.inputKey = cmp.func_74779_i("inputKey");
        }
        if (cmp.func_74764_b("outputKey")) {
            this.inputKey = cmp.func_74779_i("outputKey");
        }
        if (cmp.func_74764_b("knownMana")) {
            this.knownMana = cmp.func_74762_e("knownMana");
        }
    }
    
    public void onWanded(final EntityPlayer player, final ItemStack wand) {
        if (player == null) {
            return;
        }
        if (player.func_70093_af()) {
            this.outputting = !this.outputting;
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
        }
        if (!this.field_145850_b.field_72995_K) {
            final NBTTagCompound nbttagcompound = new NBTTagCompound();
            this.writePacketNBT(nbttagcompound);
            nbttagcompound.func_74768_a("knownMana", this.getCurrentMana());
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketUpdateTileEntity(this.field_174879_c, -999, nbttagcompound));
            }
        }
        this.field_145850_b.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 0.11f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final ItemStack pool = new ItemStack(ModBlocks.pool, 1, ((PoolVariant)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT)).ordinal());
        final String name = I18n.func_135052_a(pool.func_77977_a().replaceAll("tile.", "tile.botania:") + ".name", new Object[0]);
        final int color = 4474111;
        HUDHandler.drawSimpleManaHUD(color, this.knownMana, this.manaCap, name, res);
        final int x = res.func_78326_a() / 2 - 11;
        final int y = res.func_78328_b() / 2 + 30;
        final int u = this.outputting ? 22 : 0;
        final int v = 38;
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
        RenderHelper.drawTexturedModalRect(x, y, 0.0f, u, v, 22, 15);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ItemStack tablet = new ItemStack(ModItems.manaTablet);
        ItemManaTablet.setStackCreative(tablet);
        net.minecraft.client.renderer.RenderHelper.func_74520_c();
        mc.func_175599_af().func_180450_b(tablet, x - 20, y);
        mc.func_175599_af().func_180450_b(pool, x + 26, y);
        net.minecraft.client.renderer.RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179084_k();
    }
    
    public boolean canRecieveManaFromBursts() {
        return true;
    }
    
    @Override
    public boolean isOutputtingPower() {
        return this.outputting;
    }
    
    public int getCurrentMana() {
        if (this.field_145850_b != null) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
            if (state.func_177228_b().containsKey((Object)BotaniaStateProps.POOL_VARIANT)) {
                return (state.func_177229_b((IProperty)BotaniaStateProps.POOL_VARIANT) == PoolVariant.CREATIVE) ? 1000000 : this.mana;
            }
        }
        return 0;
    }
    
    @Override
    public String getInputKey() {
        return this.inputKey;
    }
    
    @Override
    public String getOutputKey() {
        return "";
    }
    
    @Override
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    @Override
    public void attachSpark(final ISparkEntity entity) {
    }
    
    @Override
    public ISparkEntity getAttachedSpark() {
        final List sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    @Override
    public boolean areIncomingTranfersDone() {
        return false;
    }
    
    @Override
    public int getAvailableSpaceForMana() {
        final int space = Math.max(0, this.manaCap - this.getCurrentMana());
        if (space > 0) {
            return space;
        }
        if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == ModBlocks.manaVoid) {
            return this.manaCap;
        }
        return 0;
    }
    
    @Override
    public EnumDyeColor getColor() {
        return this.color;
    }
    
    @Override
    public void setColor(final EnumDyeColor color) {
        this.color = color;
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 11);
    }
    
    @Override
    public void markDispatchable() {
        this.sendPacket = true;
    }
    
    static {
        PARTICLE_COLOR = new Color(50943);
    }
}
