// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import java.util.EnumMap;
import vazkii.botania.client.core.helper.RenderHelper;
import net.minecraft.client.gui.ScaledResolution;
import com.google.common.base.Predicates;
import net.minecraft.entity.Entity;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.nbt.NBTBase;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import javax.annotation.Nonnull;
import vazkii.botania.common.Botania;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketBotaniaEffect;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.mana.IManaPool;
import vazkii.botania.api.mana.spark.ISparkEntity;
import vazkii.botania.api.mana.spark.SparkHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import java.util.Iterator;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.init.Items;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import vazkii.botania.api.lexicon.multiblock.component.MultiblockComponent;
import vazkii.botania.api.lexicon.multiblock.component.FlowerComponent;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.init.Blocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import java.util.ArrayList;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import net.minecraft.enchantment.EnchantmentData;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ITickable;
import vazkii.botania.api.mana.spark.ISparkAttachable;

public class TileEnchanter extends TileMod implements ISparkAttachable, ITickable
{
    private static final String TAG_STAGE = "stage";
    private static final String TAG_STAGE_TICKS = "stageTicks";
    private static final String TAG_STAGE_3_END_TICKS = "stage3EndTicks";
    private static final String TAG_MANA_REQUIRED = "manaRequired";
    private static final String TAG_MANA = "mana";
    private static final String TAG_ITEM = "item";
    private static final String TAG_ENCHANTS = "enchantsToApply";
    private static final int CRAFT_EFFECT_EVENT = 0;
    public State stage;
    public int stageTicks;
    public int stage3EndTicks;
    private int manaRequired;
    private int mana;
    public ItemStack itemToEnchant;
    private final List<EnchantmentData> enchants;
    private static final BlockPos[] OBSIDIAN_LOCATIONS;
    private static final Map<EnumFacing.Axis, BlockPos[]> PYLON_LOCATIONS;
    private static final BlockPos[] FLOWER_LOCATIONS;
    
    public TileEnchanter() {
        this.stage = State.IDLE;
        this.stageTicks = 0;
        this.stage3EndTicks = 0;
        this.manaRequired = -1;
        this.mana = 0;
        this.itemToEnchant = ItemStack.field_190927_a;
        this.enchants = new ArrayList<EnchantmentData>();
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos o : TileEnchanter.OBSIDIAN_LOCATIONS) {
            mb.addComponent(o.func_177984_a(), Blocks.field_150343_Z.func_176223_P());
        }
        for (final BlockPos p : TileEnchanter.PYLON_LOCATIONS.get(EnumFacing.Axis.X)) {
            mb.addComponent(p.func_177984_a(), ModBlocks.pylon.func_176223_P());
            mb.addComponent(new FlowerComponent(p, ModBlocks.flower));
        }
        for (final BlockPos f : TileEnchanter.FLOWER_LOCATIONS) {
            mb.addComponent(new FlowerComponent(f.func_177984_a(), ModBlocks.flower));
        }
        mb.addComponent(BlockPos.field_177992_a.func_177984_a(), Blocks.field_150368_y.func_176223_P());
        return mb.makeSet();
    }
    
    public void onWanded(final EntityPlayer player, final ItemStack wand) {
        if (this.stage != State.IDLE || this.itemToEnchant.func_190926_b() || !this.itemToEnchant.func_77956_u()) {
            return;
        }
        final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - 2), (double)this.field_174879_c.func_177956_o(), (double)(this.field_174879_c.func_177952_p() - 2), (double)(this.field_174879_c.func_177958_n() + 3), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 3)));
        final int count = items.size();
        if (count > 0 && !this.field_145850_b.field_72995_K) {
            for (final EntityItem entity : items) {
                final ItemStack item = entity.func_92059_d();
                if (item.func_77973_b() == Items.field_151134_bR) {
                    final NBTTagList enchants = ItemEnchantedBook.func_92110_g(item);
                    if (enchants.func_74745_c() <= 0) {
                        continue;
                    }
                    final NBTTagCompound enchant = enchants.func_150305_b(0);
                    final short id = enchant.func_74765_d("id");
                    if (this.isEnchantmentValid(Enchantment.func_185262_c((int)id))) {
                        this.advanceStage();
                        return;
                    }
                    continue;
                }
            }
        }
    }
    
    private void gatherEnchants() {
        if (!this.field_145850_b.field_72995_K && this.stageTicks % 20 == 0) {
            final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, new AxisAlignedBB((double)(this.field_174879_c.func_177958_n() - 2), (double)this.field_174879_c.func_177956_o(), (double)(this.field_174879_c.func_177952_p() - 2), (double)(this.field_174879_c.func_177958_n() + 3), (double)(this.field_174879_c.func_177956_o() + 1), (double)(this.field_174879_c.func_177952_p() + 3)));
            boolean addedEnch = false;
            for (final EntityItem entity : items) {
                final ItemStack item = entity.func_92059_d();
                if (item.func_77973_b() == Items.field_151134_bR) {
                    final NBTTagList enchants = ItemEnchantedBook.func_92110_g(item);
                    if (enchants.func_74745_c() <= 0) {
                        continue;
                    }
                    final NBTTagCompound enchant = enchants.func_150305_b(0);
                    final short enchantId = enchant.func_74765_d("id");
                    final short enchantLvl = enchant.func_74765_d("lvl");
                    final Enchantment ench = Enchantment.func_185262_c((int)enchantId);
                    if (!this.hasEnchantAlready(ench) && this.isEnchantmentValid(ench)) {
                        this.enchants.add(new EnchantmentData(ench, (int)enchantLvl));
                        this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.ding, SoundCategory.BLOCKS, 1.0f, 1.0f);
                        addedEnch = true;
                        break;
                    }
                    continue;
                }
            }
            if (!addedEnch) {
                if (this.enchants.isEmpty()) {
                    this.stage = State.IDLE;
                }
                else {
                    this.advanceStage();
                }
            }
        }
    }
    
    private void gatherMana(final EnumFacing.Axis axis) {
        if (this.manaRequired == -1) {
            this.manaRequired = 0;
            for (final EnchantmentData data : this.enchants) {
                this.manaRequired += (int)(5000.0f * ((15 - Math.min(15, data.field_76302_b.func_77324_c().func_185270_a())) * 1.05f) * ((3.0f + data.field_76303_c * data.field_76303_c) * 0.25f) * (0.9f + this.enchants.size() * 0.05f) * (data.field_76302_b.func_185261_e() ? 1.25f : 1.0f));
            }
        }
        else if (this.mana >= this.manaRequired) {
            this.manaRequired = 0;
            for (final BlockPos pylon : TileEnchanter.PYLON_LOCATIONS.get(axis)) {
                final TileEntity te = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)pylon));
                if (te instanceof TilePylon) {
                    ((TilePylon)te).activated = false;
                }
            }
            this.advanceStage();
        }
        else {
            final ISparkEntity spark = this.getAttachedSpark();
            if (spark != null) {
                final List<ISparkEntity> sparkEntities = SparkHelper.getSparksAround(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5);
                for (final ISparkEntity otherSpark : sparkEntities) {
                    if (spark == otherSpark) {
                        continue;
                    }
                    if (otherSpark.getAttachedTile() == null || !(otherSpark.getAttachedTile() instanceof IManaPool)) {
                        continue;
                    }
                    otherSpark.registerTransfer(spark);
                }
            }
            if (this.stageTicks % 5 == 0) {
                this.sync();
            }
        }
    }
    
    public void func_73660_a() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
        final EnumFacing.Axis axis = (EnumFacing.Axis)state.func_177229_b((IProperty)BotaniaStateProps.ENCHANTER_DIRECTION);
        for (final BlockPos pylon : TileEnchanter.PYLON_LOCATIONS.get(axis)) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177971_a((Vec3i)pylon));
            if (tile instanceof TilePylon) {
                ((TilePylon)tile).activated = (this.stage == State.GATHER_MANA);
                if (this.stage == State.GATHER_MANA) {
                    ((TilePylon)tile).centerPos = this.field_174879_c;
                }
            }
        }
        if (this.stage != State.IDLE) {
            ++this.stageTicks;
        }
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        if (!canEnchanterExist(this.field_145850_b, this.field_174879_c, axis)) {
            this.field_145850_b.func_180501_a(this.field_174879_c, Blocks.field_150368_y.func_176223_P(), 3);
            PacketHandler.sendToNearby(this.field_145850_b, this.field_174879_c, (IMessage)new PacketBotaniaEffect(PacketBotaniaEffect.EffectType.ENCHANTER_DESTROY, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 0.5, this.field_174879_c.func_177952_p() + 0.5, new int[0]));
            this.field_145850_b.func_184133_a((EntityPlayer)null, this.field_174879_c, ModSounds.enchanterFade, SoundCategory.BLOCKS, 0.5f, 10.0f);
        }
        switch (this.stage) {
            case GATHER_ENCHANTS: {
                this.gatherEnchants();
                break;
            }
            case GATHER_MANA: {
                this.gatherMana(axis);
                break;
            }
            case DO_ENCHANT: {
                if (this.stageTicks >= 100) {
                    for (final EnchantmentData data : this.enchants) {
                        if (EnchantmentHelper.func_77506_a(data.field_76302_b, this.itemToEnchant) == 0) {
                            this.itemToEnchant.func_77966_a(data.field_76302_b, data.field_76303_c);
                        }
                    }
                    this.enchants.clear();
                    this.manaRequired = -1;
                    this.mana = 0;
                    this.field_145850_b.func_175641_c(this.func_174877_v(), ModBlocks.enchanter, 0, 0);
                    this.advanceStage();
                    break;
                }
                break;
            }
            case RESET: {
                if (this.stageTicks >= 20) {
                    this.advanceStage();
                    break;
                }
                break;
            }
        }
    }
    
    private void advanceStage() {
        switch (this.stage) {
            case IDLE: {
                this.stage = State.GATHER_ENCHANTS;
                break;
            }
            case GATHER_ENCHANTS: {
                this.stage = State.GATHER_MANA;
                break;
            }
            case GATHER_MANA: {
                this.stage = State.DO_ENCHANT;
                break;
            }
            case DO_ENCHANT: {
                this.stage = State.RESET;
                this.stage3EndTicks = this.stageTicks;
                break;
            }
            case RESET: {
                this.stage = State.IDLE;
                this.stage3EndTicks = 0;
                break;
            }
        }
        this.stageTicks = 0;
        this.sync();
    }
    
    public boolean func_145842_c(final int event, final int param) {
        switch (event) {
            case 0: {
                if (this.field_145850_b.field_72995_K) {
                    for (int i = 0; i < 25; ++i) {
                        final float red = (float)Math.random();
                        final float green = (float)Math.random();
                        final float blue = (float)Math.random();
                        Botania.proxy.sparkleFX(this.func_174877_v().func_177958_n() + Math.random() * 0.4 - 0.2, this.func_174877_v().func_177956_o(), this.func_174877_v().func_177952_p() + Math.random() * 0.4 - 0.2, red, green, blue, (float)Math.random(), 10);
                    }
                    this.field_145850_b.func_184134_a((double)this.field_174879_c.func_177958_n(), (double)this.field_174879_c.func_177956_o(), (double)this.field_174879_c.func_177952_p(), ModSounds.enchanterEnchant, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
                }
                return true;
            }
            default: {
                return super.func_145842_c(event, param);
            }
        }
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileEnchanter.INFINITE_EXTENT_AABB;
    }
    
    public int getCurrentMana() {
        return this.mana;
    }
    
    public boolean isFull() {
        return this.mana >= this.manaRequired;
    }
    
    public void recieveMana(final int mana) {
        this.mana = Math.min(this.manaRequired, this.mana + mana);
    }
    
    public boolean canRecieveManaFromBursts() {
        return this.manaRequired > 0;
    }
    
    public void sync() {
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.field_145850_b, this.field_174879_c);
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("mana", this.mana);
        cmp.func_74768_a("manaRequired", this.manaRequired);
        cmp.func_74768_a("stage", this.stage.ordinal());
        cmp.func_74768_a("stageTicks", this.stageTicks);
        cmp.func_74768_a("stage3EndTicks", this.stage3EndTicks);
        final NBTTagCompound itemCmp = new NBTTagCompound();
        if (!this.itemToEnchant.func_190926_b()) {
            cmp.func_74782_a("item", (NBTBase)this.itemToEnchant.func_77955_b(itemCmp));
        }
        final String enchStr = this.enchants.stream().map(e -> Enchantment.field_185264_b.func_177774_c((Object)e.field_76302_b) + "=" + e.field_76303_c).collect((Collector<? super Object, ?, String>)Collectors.joining(","));
        cmp.func_74778_a("enchantsToApply", enchStr);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.mana = cmp.func_74762_e("mana");
        this.manaRequired = cmp.func_74762_e("manaRequired");
        this.stage = State.values()[cmp.func_74762_e("stage")];
        this.stageTicks = cmp.func_74762_e("stageTicks");
        this.stage3EndTicks = cmp.func_74762_e("stage3EndTicks");
        final NBTTagCompound itemCmp = cmp.func_74775_l("item");
        this.itemToEnchant = new ItemStack(itemCmp);
        this.enchants.clear();
        final String enchStr = cmp.func_74779_i("enchantsToApply");
        if (!enchStr.isEmpty()) {
            final String[] split;
            final String[] enchTokens = split = enchStr.split(",");
            for (final String token : split) {
                final String[] entryTokens = token.split("=");
                final Enchantment ench = Enchantment.func_180305_b(entryTokens[0]);
                final int lvl = Integer.parseInt(entryTokens[1]);
                if (ench != null) {
                    this.enchants.add(new EnchantmentData(ench, lvl));
                }
            }
        }
    }
    
    private boolean hasEnchantAlready(final Enchantment enchant) {
        for (final EnchantmentData data : this.enchants) {
            if (data.field_76302_b == enchant) {
                return true;
            }
        }
        return false;
    }
    
    private boolean isEnchantmentValid(@Nullable final Enchantment ench) {
        if (ench == null || !ench.func_92089_a(this.itemToEnchant)) {
            return false;
        }
        for (final EnchantmentData data : this.enchants) {
            final Enchantment otherEnch = data.field_76302_b;
            if (!ench.func_191560_c(otherEnch)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean canEnchanterExist(final World world, final BlockPos pos, final EnumFacing.Axis axis) {
        for (final BlockPos obsidian : TileEnchanter.OBSIDIAN_LOCATIONS) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)obsidian)).func_177230_c() != Blocks.field_150343_Z) {
                return false;
            }
        }
        for (final BlockPos pylon : TileEnchanter.PYLON_LOCATIONS.get(axis)) {
            if (world.func_180495_p(pos.func_177971_a((Vec3i)pylon)).func_177230_c() != ModBlocks.pylon || !BotaniaAPI.internalHandler.isBotaniaFlower(world, pos.func_177971_a((Vec3i)pylon).func_177977_b())) {
                return false;
            }
        }
        for (final BlockPos flower : TileEnchanter.FLOWER_LOCATIONS) {
            if (!BotaniaAPI.internalHandler.isBotaniaFlower(world, pos.func_177971_a((Vec3i)flower))) {
                return false;
            }
        }
        return true;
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
        final List<Entity> sparks = this.field_145850_b.func_175647_a((Class)Entity.class, new AxisAlignedBB((double)this.field_174879_c.func_177958_n(), (double)(this.field_174879_c.func_177956_o() + 1), (double)this.field_174879_c.func_177952_p(), (double)(this.field_174879_c.func_177958_n() + 1), (double)(this.field_174879_c.func_177956_o() + 2), (double)(this.field_174879_c.func_177952_p() + 1)), Predicates.instanceOf((Class)ISparkEntity.class));
        if (sparks.size() == 1) {
            final Entity e = sparks.get(0);
            return (ISparkEntity)e;
        }
        return null;
    }
    
    @Override
    public boolean areIncomingTranfersDone() {
        return this.stage == State.DO_ENCHANT;
    }
    
    @Override
    public int getAvailableSpaceForMana() {
        return Math.max(0, this.manaRequired - this.getCurrentMana());
    }
    
    public void renderHUD(final ScaledResolution res) {
        if (this.manaRequired > 0 && !this.itemToEnchant.func_190926_b()) {
            final int x = res.func_78326_a() / 2 + 20;
            final int y = res.func_78328_b() / 2 - 8;
            RenderHelper.renderProgressPie(x, y, this.mana / (float)this.manaRequired, this.itemToEnchant);
        }
    }
    
    static {
        OBSIDIAN_LOCATIONS = new BlockPos[] { new BlockPos(0, -1, 0), new BlockPos(0, -1, 1), new BlockPos(0, -1, -1), new BlockPos(1, -1, 0), new BlockPos(-1, -1, 0), new BlockPos(0, -1, 2), new BlockPos(-1, -1, 2), new BlockPos(1, -1, 2), new BlockPos(0, -1, -2), new BlockPos(-1, -1, -2), new BlockPos(1, -1, -2), new BlockPos(2, -1, 0), new BlockPos(2, -1, 1), new BlockPos(2, -1, -1), new BlockPos(-2, -1, 0), new BlockPos(-2, -1, 1), new BlockPos(-2, -1, -1) };
        (PYLON_LOCATIONS = new EnumMap<EnumFacing.Axis, BlockPos[]>(EnumFacing.Axis.class)).put(EnumFacing.Axis.X, new BlockPos[] { new BlockPos(-5, 1, 0), new BlockPos(5, 1, 0), new BlockPos(-4, 1, 3), new BlockPos(4, 1, 3), new BlockPos(-4, 1, -3), new BlockPos(4, 1, -3) });
        TileEnchanter.PYLON_LOCATIONS.put(EnumFacing.Axis.Z, new BlockPos[] { new BlockPos(0, 1, -5), new BlockPos(0, 1, 5), new BlockPos(3, 1, -4), new BlockPos(3, 1, 4), new BlockPos(-3, 1, -4), new BlockPos(-3, 1, 4) });
        FLOWER_LOCATIONS = new BlockPos[] { new BlockPos(-1, 0, -1), new BlockPos(1, 0, -1), new BlockPos(-1, 0, 1), new BlockPos(1, 0, 1) };
    }
    
    public enum State
    {
        IDLE, 
        GATHER_ENCHANTS, 
        GATHER_MANA, 
        DO_ENCHANT, 
        RESET;
    }
}
