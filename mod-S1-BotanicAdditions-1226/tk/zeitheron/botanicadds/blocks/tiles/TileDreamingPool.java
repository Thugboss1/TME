// 
// Decompiled by Procyon v0.6.0
// 

package tk.zeitheron.botanicadds.blocks.tiles;

import vazkii.botania.common.block.tile.mana.TilePool;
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
import vazkii.botania.common.block.tile.mana.TileBellows;
import net.minecraft.util.EnumFacing;
import vazkii.botania.api.mana.IManaItem;
import net.minecraft.util.math.AxisAlignedBB;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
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
import vazkii.botania.common.block.ModBlocks;
import tk.zeitheron.botanicadds.init.BlocksBA;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.EnumDyeColor;
import java.awt.Color;
import tk.zeitheron.botanicadds.IHUDRenderable;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.IThrottledPacket;
import vazkii.botania.api.mana.spark.ISparkAttachable;
import vazkii.botania.api.mana.IKeyLocked;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.common.block.tile.TileMod;

public class TileDreamingPool extends TileMod implements IManaPool, IKeyLocked, ISparkAttachable, IThrottledPacket, ITickable, IHUDRenderable
{
    public static final Color PARTICLE_COLOR;
    public static final int MAX_MANA = 2000000;
    private static final String TAG_MANA = "Mana";
    private static final String TAG_KNOWN_MANA = "KnownMana";
    private static final String TAG_OUTPUTTING = "Outputting";
    private static final String TAG_COLOR = "Color";
    private static final String TAG_CAN_ACCEPT = "CanAccept";
    private static final String TAG_CAN_SPARE = "CanSpare";
    private static final String TAG_FRAGILE = "Fragile";
    private static final String TAG_INPUT_KEY = "InputKey";
    private static final String TAG_OUTPUT_KEY = "OutputKey";
    private static final int CRAFT_EFFECT_EVENT = 0;
    private static final int CHARGE_EFFECT_EVENT = 1;
    private boolean outputting;
    public EnumDyeColor color;
    int mana;
    private int knownMana;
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
    
    public TileDreamingPool() {
        this.outputting = false;
        this.color = EnumDyeColor.WHITE;
        this.knownMana = -1;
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
    
    public boolean shouldRefresh(final World world, final BlockPos pos, @Nonnull final IBlockState oldState, @Nonnull final IBlockState newState) {
        return oldState.func_177230_c() != newState.func_177230_c() || (oldState.func_177230_c() != BlocksBA.DREAMING_POOL || newState.func_177230_c() != BlocksBA.DREAMING_POOL);
    }
    
    public boolean isFull() {
        final Block blockBelow = this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c();
        return blockBelow != ModBlocks.manaVoid && this.getCurrentMana() >= 2000000;
    }
    
    public void recieveMana(final int mana) {
        final int old = this.mana;
        this.mana = Math.max(0, Math.min(this.getCurrentMana() + mana, 2000000));
        if (old != this.mana) {
            this.field_145850_b.func_175666_e(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177230_c());
            this.markDispatchable();
        }
    }
    
    public void func_145843_s() {
        super.func_145843_s();
        ManaNetworkEvent.removePool((TileEntity)this);
    }
    
    public void onChunkUnload() {
        super.onChunkUnload();
        ManaNetworkEvent.removePool((TileEntity)this);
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
            ((IManaDissolvable)stack.func_77973_b()).onDissolveTick((IManaPool)this, stack, item);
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
        if (!ManaNetworkHandler.instance.isPoolIn((TileEntity)this) && !this.func_145837_r()) {
            ManaNetworkEvent.addPool((TileEntity)this);
        }
        if (this.field_145850_b.field_72995_K) {
            final double particleChance = 1.0 - this.getCurrentMana() / 2000000.0 * 0.1;
            if (Math.random() > particleChance) {
                Botania.proxy.wispFX(this.field_174879_c.func_177958_n() + 0.3 + Math.random() * 0.5, this.field_174879_c.func_177956_o() + 0.6 + Math.random() * 0.25, this.field_174879_c.func_177952_p() + Math.random(), TileDreamingPool.PARTICLE_COLOR.getRed() / 255.0f, TileDreamingPool.PARTICLE_COLOR.getGreen() / 255.0f, TileDreamingPool.PARTICLE_COLOR.getBlue() / 255.0f, (float)Math.random() / 3.0f, (float)(-Math.random()) / 25.0f, 2.0f);
            }
            return;
        }
        final boolean wasDoingTransfer = this.isDoingTransfer;
        this.isDoingTransfer = false;
        if (this.soundTicks > 0) {
            --this.soundTicks;
        }
        if (this.sendPacket && this.ticks % 10 == 0) {
            VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)this);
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
            if ((!this.outputting || !mana.canReceiveManaFromPool(stack, (TileEntity)this)) && (this.outputting || !mana.canExportManaToPool(stack, (TileEntity)this))) {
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
                final int manaVal = Math.min(transfRate, Math.min(2000000 - this.getCurrentMana(), mana.getMana(stack)));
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
                VanillaPacketDispatcher.dispatchTEToNearbyPlayers((TileEntity)this);
            }
        }
        ++this.ticks;
    }
    
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("Mana", this.mana);
        cmp.func_74757_a("Outputting", this.outputting);
        cmp.func_74768_a("Color", this.color.func_176765_a());
        cmp.func_74757_a("CanAccept", this.canAccept);
        cmp.func_74757_a("CanSpare", this.canSpare);
        cmp.func_74757_a("Fragile", this.fragile);
        cmp.func_74778_a("InputKey", this.inputKey);
        cmp.func_74778_a("OutputKey", "");
    }
    
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("Mana");
        this.outputting = cmp.func_74767_n("Outputting");
        this.color = EnumDyeColor.func_176764_b(cmp.func_74762_e("Color"));
        if (cmp.func_74764_b("CanAccept")) {
            this.canAccept = cmp.func_74767_n("CanAccept");
        }
        if (cmp.func_74764_b("CanSpare")) {
            this.canSpare = cmp.func_74767_n("CanSpare");
        }
        this.fragile = cmp.func_74767_n("Fragile");
        if (cmp.func_74764_b("InputKey")) {
            this.inputKey = cmp.func_74779_i("InputKey");
        }
        if (cmp.func_74764_b("OutputKey")) {
            this.inputKey = cmp.func_74779_i("OutputKey");
        }
        if (cmp.func_74764_b("KnownMana")) {
            this.knownMana = cmp.func_74762_e("KnownMana");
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
            nbttagcompound.func_74768_a("KnownMana", this.getCurrentMana());
            if (player instanceof EntityPlayerMP) {
                ((EntityPlayerMP)player).field_71135_a.func_147359_a((Packet)new SPacketUpdateTileEntity(this.field_174879_c, -999, nbttagcompound));
            }
        }
        this.field_145850_b.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, ModSounds.ding, SoundCategory.PLAYERS, 0.11f, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
        final ItemStack pool = new ItemStack((Block)BlocksBA.DREAMING_POOL);
        final String name = I18n.func_135052_a(pool.func_77977_a().replaceAll("tile.", "tile.botania:") + ".name", new Object[0]);
        final int color = 4474111;
        HUDHandler.drawSimpleManaHUD(color, this.knownMana, 2000000, name, res);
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
    
    public boolean isOutputtingPower() {
        return this.outputting;
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public String getInputKey() {
        return this.inputKey;
    }
    
    public String getOutputKey() {
        return "";
    }
    
    public boolean canAttachSpark(final ItemStack stack) {
        return true;
    }
    
    public void attachSpark(final ISparkEntity entity) {
    }
    
    public ISparkEntity getAttachedSpark() {
        final List sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB(this.field_174879_c.func_177984_a(), this.field_174879_c.func_177984_a().func_177982_a(1, 1, 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    public boolean areIncomingTranfersDone() {
        return false;
    }
    
    public int getAvailableSpaceForMana() {
        final int space = Math.max(0, 2000000 - this.getCurrentMana());
        if (space > 0) {
            return space;
        }
        if (this.field_145850_b.func_180495_p(this.field_174879_c.func_177977_b()).func_177230_c() == ModBlocks.manaVoid) {
            return 2000000;
        }
        return 0;
    }
    
    public EnumDyeColor getColor() {
        return this.color;
    }
    
    public void setColor(final EnumDyeColor color) {
        this.color = color;
        this.field_145850_b.func_184138_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c), this.field_145850_b.func_180495_p(this.field_174879_c), 11);
    }
    
    public void markDispatchable() {
        this.sendPacket = true;
    }
    
    public void renderHUDPlz(final Minecraft mc, final ScaledResolution res) {
        final ItemStack stack = mc.field_71439_g.func_184614_ca();
        final RecipeManaInfusion recipe = TilePool.getMatchingRecipe(stack, this.func_145831_w().func_180495_p(this.func_174877_v().func_177977_b()));
        if (recipe != null) {
            final int x = res.func_78326_a() / 2 - 11;
            final int y = res.func_78328_b() / 2 + 10;
            final int u = (this.getCurrentMana() >= recipe.getManaToConsume()) ? 0 : 22;
            final int v = (mc.field_71439_g.func_70005_c_().equals("haighyorkie") && mc.field_71439_g.func_70093_af()) ? 23 : 8;
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            mc.field_71446_o.func_110577_a(HUDHandler.manaBar);
            RenderHelper.drawTexturedModalRect(x, y, 0.0f, u, v, 22, 15);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            net.minecraft.client.renderer.RenderHelper.func_74520_c();
            mc.func_175599_af().func_180450_b(stack, x - 20, y);
            mc.func_175599_af().func_180450_b(recipe.getOutput(), x + 26, y);
            mc.func_175599_af().func_175030_a(mc.field_71466_p, recipe.getOutput(), x + 26, y);
            net.minecraft.client.renderer.RenderHelper.func_74518_a();
            GlStateManager.func_179140_f();
            GlStateManager.func_179084_k();
        }
    }
    
    static {
        PARTICLE_COLOR = new Color(50943);
    }
}
