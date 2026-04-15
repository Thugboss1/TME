// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.tile;

import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import vazkii.botania.common.block.tile.mana.TilePool;
import javax.annotation.Nullable;
import net.minecraft.util.math.Vec3i;
import vazkii.botania.api.state.enums.PylonVariant;
import net.minecraft.init.Blocks;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.ILexicon;
import vazkii.botania.common.Botania;
import net.minecraft.init.Items;
import net.minecraftforge.oredict.OreDictionary;
import vazkii.botania.api.recipe.RecipeElvenTrade;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.item.ModItems;
import java.util.Iterator;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import vazkii.botania.api.recipe.IElvenItem;
import vazkii.botania.common.item.ItemLexicon;
import net.minecraft.entity.item.EntityItem;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.tileentity.TileEntity;
import vazkii.botania.api.recipe.ElvenPortalUpdateEvent;
import vazkii.botania.api.state.enums.AlfPortalState;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.enums.LivingWoodVariant;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.common.block.ModBlocks;
import vazkii.botania.api.lexicon.multiblock.Multiblock;
import vazkii.botania.api.lexicon.multiblock.MultiblockSet;
import java.util.ArrayList;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.ITickable;

public class TileAlfPortal extends TileMod implements ITickable
{
    private static final BlockPos[] LIVINGWOOD_POSITIONS;
    private static final BlockPos[] GLIMMERING_LIVINGWOOD_POSITIONS;
    private static final BlockPos[] AIR_POSITIONS;
    private static final String TAG_TICKS_OPEN = "ticksOpen";
    private static final String TAG_TICKS_SINCE_LAST_ITEM = "ticksSinceLastItem";
    private static final String TAG_STACK_COUNT = "stackCount";
    private static final String TAG_STACK = "portalStack";
    private static final String TAG_PORTAL_FLAG = "_elvenPortal";
    private final List<ItemStack> stacksIn;
    public int ticksOpen;
    private int ticksSinceLastItem;
    private boolean closeNow;
    private boolean explode;
    private static final Function<BlockPos, BlockPos> CONVERTER_X_Z;
    private static final Function<double[], double[]> CONVERTER_X_Z_FP;
    private static final Function<BlockPos, BlockPos> CONVERTER_Z_SWAP;
    
    public TileAlfPortal() {
        this.stacksIn = new ArrayList<ItemStack>();
        this.ticksOpen = 0;
        this.ticksSinceLastItem = 0;
        this.closeNow = false;
        this.explode = false;
    }
    
    public static MultiblockSet makeMultiblockSet() {
        final Multiblock mb = new Multiblock();
        for (final BlockPos l : TileAlfPortal.LIVINGWOOD_POSITIONS) {
            mb.addComponent(l.func_177984_a(), ModBlocks.livingwood.func_176223_P());
        }
        for (final BlockPos g : TileAlfPortal.GLIMMERING_LIVINGWOOD_POSITIONS) {
            mb.addComponent(g.func_177984_a(), ModBlocks.livingwood.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.GLIMMERING));
        }
        mb.addComponent(new BlockPos(0, 1, 0), ModBlocks.alfPortal.func_176223_P());
        mb.setRenderOffset(new BlockPos(0, -1, 0));
        return mb.makeSet();
    }
    
    public void func_73660_a() {
        final IBlockState iBlockState = this.field_145850_b.func_180495_p(this.func_174877_v());
        if (iBlockState.func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE) == AlfPortalState.OFF) {
            this.ticksOpen = 0;
            return;
        }
        final AlfPortalState state = (AlfPortalState)iBlockState.func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE);
        final AlfPortalState newState = this.getValidState();
        ++this.ticksOpen;
        final AxisAlignedBB aabb = this.getPortalAABB();
        final boolean open = this.ticksOpen > 60;
        final ElvenPortalUpdateEvent event = new ElvenPortalUpdateEvent(this, aabb, open, this.stacksIn);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (this.ticksOpen > 60) {
            ++this.ticksSinceLastItem;
            if (ConfigHandler.elfPortalParticlesEnabled) {
                this.blockParticle(state);
            }
            final List<EntityItem> items = this.field_145850_b.func_72872_a((Class)EntityItem.class, aabb);
            if (!this.field_145850_b.field_72995_K) {
                for (final EntityItem item : items) {
                    if (item.field_70128_L) {
                        continue;
                    }
                    final ItemStack stack = item.func_92059_d();
                    final boolean consume = !item.getEntityData().func_74764_b("_elvenPortal") && (stack.func_77973_b() instanceof ItemLexicon || (!(stack.func_77973_b() instanceof IElvenItem) || !((IElvenItem)stack.func_77973_b()).isElvenItem(stack)));
                    if (!consume) {
                        continue;
                    }
                    item.func_70106_y();
                    if (this.validateItemUsage(stack)) {
                        this.addItem(stack);
                    }
                    this.ticksSinceLastItem = 0;
                }
            }
            if (this.ticksSinceLastItem >= 4 && !this.field_145850_b.field_72995_K) {
                this.resolveRecipes();
            }
        }
        if (this.closeNow) {
            this.field_145850_b.func_180501_a(this.func_174877_v(), ModBlocks.alfPortal.func_176223_P(), 3);
            for (int i = 0; i < 36; ++i) {
                this.blockParticle(state);
            }
            this.closeNow = false;
        }
        else if (newState != state) {
            if (newState == AlfPortalState.OFF) {
                for (int i = 0; i < 36; ++i) {
                    this.blockParticle(state);
                }
            }
            this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.ALFPORTAL_STATE, (Comparable)newState), 3);
        }
        else if (this.explode) {
            this.field_145850_b.func_72876_a((Entity)null, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 2.0, this.field_174879_c.func_177952_p() + 0.5, 3.0f, true);
            this.explode = false;
        }
    }
    
    private boolean validateItemUsage(final ItemStack inputStack) {
        if (inputStack.func_77973_b() == ModItems.lexicon) {
            return true;
        }
        for (final RecipeElvenTrade recipe : BotaniaAPI.elvenTradeRecipes) {
            for (final Object o : recipe.getInputs()) {
                if (o instanceof String) {
                    for (final ItemStack target : OreDictionary.getOres((String)o)) {
                        if (OreDictionary.itemMatches(target, inputStack, false)) {
                            return true;
                        }
                    }
                }
                else {
                    if (!(o instanceof ItemStack)) {
                        continue;
                    }
                    final ItemStack target2 = (ItemStack)o;
                    if (inputStack.func_77973_b() == target2.func_77973_b() && inputStack.func_77952_i() == target2.func_77952_i()) {
                        return true;
                    }
                    continue;
                }
            }
        }
        if (inputStack.func_77973_b() == Items.field_151025_P) {
            this.explode = true;
        }
        return false;
    }
    
    private void blockParticle(final AlfPortalState state) {
        final int i = this.field_145850_b.field_73012_v.nextInt(TileAlfPortal.AIR_POSITIONS.length);
        double[] pos = { TileAlfPortal.AIR_POSITIONS[i].func_177958_n() + 0.5f, TileAlfPortal.AIR_POSITIONS[i].func_177956_o() + 0.5f, TileAlfPortal.AIR_POSITIONS[i].func_177952_p() + 0.5f };
        if (state == AlfPortalState.ON_X) {
            pos = TileAlfPortal.CONVERTER_X_Z_FP.apply(pos);
        }
        final float motionMul = 0.2f;
        Botania.proxy.wispFX(this.func_174877_v().func_177958_n() + pos[0], this.func_174877_v().func_177956_o() + pos[1], this.func_174877_v().func_177952_p() + pos[2], (float)(Math.random() * 0.25), (float)(Math.random() * 0.5 + 0.5), (float)(Math.random() * 0.25), (float)(Math.random() * 0.15000000596046448 + 0.10000000149011612), (float)(Math.random() - 0.5) * motionMul, (float)(Math.random() - 0.5) * motionMul, (float)(Math.random() - 0.5) * motionMul);
    }
    
    public boolean onWanded() {
        final AlfPortalState state = (AlfPortalState)this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE);
        if (state == AlfPortalState.OFF) {
            final AlfPortalState newState = this.getValidState();
            if (newState != AlfPortalState.OFF) {
                this.field_145850_b.func_180501_a(this.func_174877_v(), this.field_145850_b.func_180495_p(this.func_174877_v()).func_177226_a((IProperty)BotaniaStateProps.ALFPORTAL_STATE, (Comparable)newState), 3);
                return true;
            }
        }
        return false;
    }
    
    private AxisAlignedBB getPortalAABB() {
        AxisAlignedBB aabb = new AxisAlignedBB(this.field_174879_c.func_177982_a(-1, 1, 0), this.field_174879_c.func_177982_a(2, 4, 1));
        if (this.field_145850_b.func_180495_p(this.func_174877_v()).func_177229_b((IProperty)BotaniaStateProps.ALFPORTAL_STATE) == AlfPortalState.ON_X) {
            aabb = new AxisAlignedBB(this.field_174879_c.func_177982_a(0, 1, -1), this.field_174879_c.func_177982_a(1, 4, 2));
        }
        return aabb;
    }
    
    private void addItem(final ItemStack stack) {
        final int size = stack.func_190916_E();
        stack.func_190920_e(1);
        for (int i = 0; i < size; ++i) {
            this.stacksIn.add(stack.func_77946_l());
        }
    }
    
    private void resolveRecipes() {
        int i = 0;
        for (final ItemStack stack : this.stacksIn) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof ILexicon) {
                final ILexicon lexicon = (ILexicon)stack.func_77973_b();
                if (!lexicon.isKnowledgeUnlocked(stack, BotaniaAPI.elvenKnowledge)) {
                    lexicon.unlockKnowledge(stack, BotaniaAPI.elvenKnowledge);
                    ItemLexicon.setForcedPage(stack, LexiconData.elvenMessage.getUnlocalizedName());
                    this.spawnItem(stack);
                    this.stacksIn.remove(i);
                    return;
                }
            }
            ++i;
        }
        for (final RecipeElvenTrade recipe : BotaniaAPI.elvenTradeRecipes) {
            if (recipe.matches(this.stacksIn, false)) {
                if (this.consumeMana(null, 500, false)) {
                    recipe.matches(this.stacksIn, true);
                    for (final ItemStack output : recipe.getOutputs()) {
                        this.spawnItem(output.func_77946_l());
                    }
                    break;
                }
                break;
            }
        }
    }
    
    private void spawnItem(final ItemStack stack) {
        final EntityItem item = new EntityItem(this.field_145850_b, this.field_174879_c.func_177958_n() + 0.5, this.field_174879_c.func_177956_o() + 1.5, this.field_174879_c.func_177952_p() + 0.5, stack);
        item.getEntityData().func_74757_a("_elvenPortal", true);
        this.field_145850_b.func_72838_d((Entity)item);
        this.ticksSinceLastItem = 0;
    }
    
    @Nonnull
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound cmp) {
        final NBTTagCompound ret = super.func_189515_b(cmp);
        cmp.func_74768_a("stackCount", this.stacksIn.size());
        int i = 0;
        for (final ItemStack stack : this.stacksIn) {
            final NBTTagCompound stackcmp = stack.func_77955_b(new NBTTagCompound());
            cmp.func_74782_a("portalStack" + i, (NBTBase)stackcmp);
            ++i;
        }
        return ret;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound cmp) {
        super.func_145839_a(cmp);
        final int count = cmp.func_74762_e("stackCount");
        this.stacksIn.clear();
        for (int i = 0; i < count; ++i) {
            final NBTTagCompound stackcmp = cmp.func_74775_l("portalStack" + i);
            final ItemStack stack = new ItemStack(stackcmp);
            this.stacksIn.add(stack);
        }
    }
    
    @Override
    public void writePacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("ticksOpen", this.ticksOpen);
        cmp.func_74768_a("ticksSinceLastItem", this.ticksSinceLastItem);
    }
    
    @Override
    public void readPacketNBT(final NBTTagCompound cmp) {
        this.ticksOpen = cmp.func_74762_e("ticksOpen");
        this.ticksSinceLastItem = cmp.func_74762_e("ticksSinceLastItem");
    }
    
    private AlfPortalState getValidState() {
        if (this.checkConverter(null)) {
            return AlfPortalState.ON_Z;
        }
        if (this.checkConverter(TileAlfPortal.CONVERTER_X_Z)) {
            return AlfPortalState.ON_X;
        }
        return AlfPortalState.OFF;
    }
    
    private boolean checkConverter(final Function<BlockPos, BlockPos> baseConverter) {
        return this.checkMultipleConverters(baseConverter) || this.checkMultipleConverters(TileAlfPortal.CONVERTER_Z_SWAP, baseConverter);
    }
    
    @SafeVarargs
    private final boolean checkMultipleConverters(final Function<BlockPos, BlockPos>... converters) {
        if (!this.check2DArray(TileAlfPortal.AIR_POSITIONS, Blocks.field_150350_a.func_176223_P(), true, converters)) {
            return false;
        }
        if (!this.check2DArray(TileAlfPortal.LIVINGWOOD_POSITIONS, ModBlocks.livingwood.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.DEFAULT), false, converters)) {
            return false;
        }
        if (!this.check2DArray(TileAlfPortal.GLIMMERING_LIVINGWOOD_POSITIONS, ModBlocks.livingwood.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.LIVINGWOOD_VARIANT, (Comparable)LivingWoodVariant.GLIMMERING), false, converters)) {
            return false;
        }
        this.lightPylons();
        return true;
    }
    
    public List<BlockPos> locatePylons() {
        final List<BlockPos> list = new ArrayList<BlockPos>();
        final int range = 5;
        final IBlockState pylonState = ModBlocks.pylon.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.PYLON_VARIANT, (Comparable)PylonVariant.NATURA);
        final IBlockState poolState = ModBlocks.pool.func_176223_P();
        for (int i = -range; i < range + 1; ++i) {
            for (int j = -range; j < range + 1; ++j) {
                for (int k = -range; k < range + 1; ++k) {
                    final BlockPos pos = new BlockPos(i, j, k);
                    if (this.checkPosition(pos, pylonState, false) && this.checkPosition(pos.func_177977_b(), poolState, true)) {
                        list.add(pos);
                    }
                }
            }
        }
        return list;
    }
    
    public void lightPylons() {
        if (this.ticksOpen < 50) {
            return;
        }
        final List<BlockPos> pylons = this.locatePylons();
        for (final BlockPos pos : pylons) {
            final TileEntity tile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177971_a((Vec3i)pos));
            if (tile instanceof TilePylon) {
                final TilePylon pylon = (TilePylon)tile;
                pylon.activated = true;
                pylon.centerPos = this.func_174877_v();
            }
        }
        if (this.ticksOpen == 50) {
            this.consumeMana(pylons, 200000, true);
        }
    }
    
    public boolean consumeMana(@Nullable List<BlockPos> pylons, final int totalCost, final boolean close) {
        final List<TilePool> consumePools = new ArrayList<TilePool>();
        int consumed = 0;
        if (pylons == null) {
            pylons = this.locatePylons();
        }
        if (pylons.size() < 2) {
            this.closeNow = true;
            return false;
        }
        final int costPer = Math.max(1, totalCost / pylons.size());
        final int expectedConsumption = costPer * pylons.size();
        for (final BlockPos pos : pylons) {
            TileEntity tile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177971_a((Vec3i)pos));
            if (tile instanceof TilePylon) {
                final TilePylon pylon = (TilePylon)tile;
                pylon.activated = true;
                pylon.centerPos = this.func_174877_v();
            }
            tile = this.field_145850_b.func_175625_s(this.func_174877_v().func_177971_a((Vec3i)pos).func_177977_b());
            if (tile instanceof TilePool) {
                final TilePool pool = (TilePool)tile;
                if (pool.getCurrentMana() < costPer) {
                    this.closeNow = (this.closeNow || close);
                    return false;
                }
                if (this.field_145850_b.field_72995_K) {
                    continue;
                }
                consumePools.add(pool);
                consumed += costPer;
            }
        }
        if (consumed >= expectedConsumption) {
            for (final TilePool pool2 : consumePools) {
                pool2.recieveMana(-costPer);
            }
            return true;
        }
        return false;
    }
    
    @SafeVarargs
    private final boolean check2DArray(final BlockPos[] positions, final IBlockState state, final boolean onlyCheckBlock, final Function<BlockPos, BlockPos>... converters) {
        for (BlockPos pos : positions) {
            for (final Function<BlockPos, BlockPos> f : converters) {
                if (f != null) {
                    pos = f.apply(pos);
                }
            }
            if (!this.checkPosition(pos, state, onlyCheckBlock)) {
                return false;
            }
        }
        return true;
    }
    
    private boolean checkPosition(final BlockPos pos, final IBlockState state, final boolean onlyCheckBlock) {
        final BlockPos pos_ = this.func_174877_v().func_177971_a((Vec3i)pos);
        final IBlockState stateat = this.field_145850_b.func_180495_p(pos_);
        final Block blockat = stateat.func_177230_c();
        if (state.func_177230_c() == Blocks.field_150350_a) {
            if (!blockat.isAir(stateat, (IBlockAccess)this.field_145850_b, pos_)) {
                return false;
            }
        }
        else if (blockat != state.func_177230_c()) {
            return false;
        }
        return onlyCheckBlock || stateat == state;
    }
    
    @Nonnull
    public AxisAlignedBB getRenderBoundingBox() {
        return TileAlfPortal.INFINITE_EXTENT_AABB;
    }
    
    static {
        LIVINGWOOD_POSITIONS = new BlockPos[] { new BlockPos(-1, 0, 0), new BlockPos(1, 0, 0), new BlockPos(-2, 1, 0), new BlockPos(2, 1, 0), new BlockPos(-2, 3, 0), new BlockPos(2, 3, 0), new BlockPos(-1, 4, 0), new BlockPos(1, 4, 0) };
        GLIMMERING_LIVINGWOOD_POSITIONS = new BlockPos[] { new BlockPos(-2, 2, 0), new BlockPos(2, 2, 0), new BlockPos(0, 4, 0) };
        AIR_POSITIONS = new BlockPos[] { new BlockPos(-1, 1, 0), new BlockPos(0, 1, 0), new BlockPos(1, 1, 0), new BlockPos(-1, 2, 0), new BlockPos(0, 2, 0), new BlockPos(1, 2, 0), new BlockPos(-1, 3, 0), new BlockPos(0, 3, 0), new BlockPos(1, 3, 0) };
        CONVERTER_X_Z = (input -> new BlockPos(input.func_177952_p(), input.func_177956_o(), input.func_177958_n()));
        CONVERTER_X_Z_FP = (input -> new double[] { input[2], input[1], input[0] });
        CONVERTER_Z_SWAP = (input -> new BlockPos(input.func_177958_n(), input.func_177956_o(), -input.func_177952_p()));
    }
}
