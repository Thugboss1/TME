// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client.scanning;

import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nullable;
import java.util.Objects;
import net.minecraft.block.properties.IProperty;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import java.util.regex.Matcher;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.google.common.collect.UnmodifiableIterator;
import gnu.trove.map.TObjectIntMap;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.oredict.OreDictionary;
import li.cil.scannable.util.BlockUtils;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import java.util.HashSet;
import java.util.Arrays;
import li.cil.scannable.common.Scannable;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import java.util.Set;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import li.cil.scannable.api.scanning.ScanResult;
import java.util.function.Consumer;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import li.cil.scannable.common.item.ItemScannerModuleBlockConfigurable;
import net.minecraft.util.math.Vec3d;
import java.util.Collection;
import li.cil.scannable.common.config.Settings;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.HashMap;
import java.util.ArrayList;
import gnu.trove.map.hash.TIntIntHashMap;
import java.util.Map;
import net.minecraft.util.math.BlockPos;
import java.util.List;
import java.util.BitSet;
import gnu.trove.map.TIntIntMap;
import java.util.regex.Pattern;
import li.cil.scannable.api.prefab.AbstractScanResultProvider;

public final class ScanResultProviderBlock extends AbstractScanResultProvider
{
    public static final ScanResultProviderBlock INSTANCE;
    private static final int DEFAULT_COLOR = 4482764;
    private static final float BASE_ALPHA = 0.25f;
    private static final float MIN_ALPHA = 0.13f;
    private static final float STATE_SCANNED_ALPHA = 0.7f;
    private static final Pattern STATE_DESC_PATTERN;
    private final TIntIntMap blockColors;
    private final BitSet oresCommon;
    private final BitSet oresRare;
    private final BitSet fluids;
    private boolean scanCommon;
    private boolean scanRare;
    private boolean scanFluids;
    private final List<ScanFilter> scanFilters;
    private float sqRadius;
    private float sqOreRadius;
    private BlockPos min;
    private BlockPos max;
    private int blocksPerTick;
    private int x;
    private int y;
    private int z;
    private final Map<BlockPos, ScanResultOre> resultClusters;
    private final List<ScanResultOre> nonCulledResults;
    
    private ScanResultProviderBlock() {
        this.blockColors = (TIntIntMap)new TIntIntHashMap();
        this.oresCommon = new BitSet();
        this.oresRare = new BitSet();
        this.fluids = new BitSet();
        this.scanFilters = new ArrayList<ScanFilter>();
        this.resultClusters = new HashMap<BlockPos, ScanResultOre>();
        this.nonCulledResults = new ArrayList<ScanResultOre>();
    }
    
    @SideOnly(Side.CLIENT)
    public void rebuildOreCache() {
        this.blockColors.clear();
        this.oresCommon.clear();
        this.oresRare.clear();
        this.fluids.clear();
        this.buildOreCache();
    }
    
    @Override
    public int getEnergyCost(final EntityPlayer player, final ItemStack module) {
        if (Items.isModuleOreCommon(module)) {
            return Settings.getEnergyCostModuleOreCommon();
        }
        if (Items.isModuleOreRare(module)) {
            return Settings.getEnergyCostModuleOreRare();
        }
        if (Items.isModuleBlock(module)) {
            return Settings.getEnergyCostModuleBlock();
        }
        if (Items.isModuleFluid(module)) {
            return Settings.getEnergyCostModuleFluid();
        }
        throw new IllegalArgumentException(String.format("Module not supported by this provider: %s", module));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void initialize(final EntityPlayer player, final Collection<ItemStack> modules, final Vec3d center, final float radius, final int scanTicks) {
        super.initialize(player, modules, center, computeRadius(modules, radius), scanTicks);
        this.scanCommon = false;
        this.scanRare = false;
        this.scanFluids = false;
        this.scanFilters.clear();
        for (final ItemStack module : modules) {
            this.scanCommon |= Items.isModuleOreCommon(module);
            this.scanRare |= Items.isModuleOreRare(module);
            this.scanFluids |= Items.isModuleFluid(module);
            if (Items.isModuleBlock(module)) {
                final IBlockState state = ItemScannerModuleBlockConfigurable.getBlockState(module);
                if (state == null) {
                    continue;
                }
                this.scanFilters.add(new ScanFilter(state));
            }
        }
        this.sqRadius = this.radius * this.radius;
        this.sqOreRadius = radius * 0.25f;
        this.sqOreRadius *= this.sqOreRadius;
        this.min = new BlockPos(center).func_177963_a((double)(-this.radius), (double)(-this.radius), (double)(-this.radius));
        this.max = new BlockPos(center).func_177963_a((double)this.radius, (double)this.radius, (double)this.radius);
        this.x = this.min.func_177958_n();
        this.y = this.min.func_177956_o() - 1;
        this.z = this.min.func_177952_p();
        final BlockPos size = this.max.func_177973_b((Vec3i)this.min);
        final int count = (size.func_177958_n() + 1) * (size.func_177956_o() + 1) * (size.func_177952_p() + 1);
        this.blocksPerTick = MathHelper.func_76123_f(count / (float)scanTicks);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void computeScanResults(final Consumer<ScanResult> callback) {
        final World world = this.player.func_130014_f_();
        final Set<Block> blacklist = Settings.getBlockBlacklistSet();
        for (int i = 0; i < this.blocksPerTick; ++i) {
            if (!this.moveNext(world)) {
                return;
            }
            if (this.center.func_186679_c(this.x + 0.5, this.y + 0.5, this.z + 0.5) <= this.sqRadius) {
                final BlockPos pos = new BlockPos(this.x, this.y, this.z);
                IBlockState state = world.func_180495_p(pos);
                if (!blacklist.contains(state.func_177230_c())) {
                    state = state.func_185899_b((IBlockAccess)world, pos);
                    if (!blacklist.contains(state.func_177230_c())) {
                        final int stateId = Block.func_176210_f(state);
                        if (this.anyFilterMatches(state) && !this.tryAddToCluster(pos, stateId)) {
                            final ScanResultOre result = new ScanResultOre(stateId, pos, 0.7f);
                            callback.accept(result);
                            this.resultClusters.put(pos, result);
                        }
                        else if (this.scanCommon || this.scanRare || this.scanFluids) {
                            if (this.center.func_186679_c(this.x + 0.5, this.y + 0.5, this.z + 0.5) <= this.sqOreRadius) {
                                final boolean matches = (this.scanCommon && this.oresCommon.get(stateId)) || (this.scanRare && this.oresRare.get(stateId)) || (this.scanFluids && this.fluids.get(stateId));
                                if (matches && !this.tryAddToCluster(pos, stateId)) {
                                    final ScanResultOre result2 = new ScanResultOre(stateId, pos);
                                    callback.accept(result2);
                                    this.resultClusters.put(pos, result2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    private boolean anyFilterMatches(final IBlockState state) {
        for (final ScanFilter filter : this.scanFilters) {
            if (filter.matches(state)) {
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean isValid(final ScanResult result) {
        return ((ScanResultOre)result).isRoot();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void render(final Entity entity, final List<ScanResult> results, final float partialTicks) {
        final double posX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * partialTicks;
        final double posY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * partialTicks;
        final double posZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * partialTicks;
        final Vec3d lookVec = entity.func_70676_i(partialTicks).func_72432_b();
        final Vec3d viewerEyes = entity.func_174824_e(partialTicks);
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GlStateManager.func_179147_l();
        GlStateManager.func_179090_x();
        GlStateManager.func_179112_b(770, 1);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-posX, -posY, -posZ);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        final float colorNormalizer = 0.003921569f;
        for (final ScanResult result : results) {
            final ScanResultOre resultOre = (ScanResultOre)result;
            if (resultOre.bounds.func_72318_a(viewerEyes)) {
                this.nonCulledResults.add(resultOre);
            }
            else {
                final Vec3d toResult = resultOre.getPosition().func_178788_d(viewerEyes);
                final float lookDirDot = (float)lookVec.func_72430_b(toResult.func_72432_b());
                final float sqLookDirDot = lookDirDot * lookDirDot;
                final float sq2LookDirDot = sqLookDirDot * sqLookDirDot;
                final float focusScale = MathHelper.func_76131_a(sq2LookDirDot * sq2LookDirDot + 0.005f, 0.5f, 1.0f);
                int color;
                if (this.blockColors.containsKey(resultOre.stateId)) {
                    color = this.blockColors.get(resultOre.stateId);
                }
                else {
                    color = 4482764;
                }
                final float r = (color >> 16 & 0xFF) * 0.003921569f;
                final float g = (color >> 8 & 0xFF) * 0.003921569f;
                final float b = (color & 0xFF) * 0.003921569f;
                final float a = Math.max(0.13f, Math.max(0.25f, resultOre.getAlphaOverride()) * focusScale);
                AbstractScanResultProvider.drawCube(resultOre.bounds.field_72340_a, resultOre.bounds.field_72338_b, resultOre.bounds.field_72339_c, resultOre.bounds.field_72336_d, resultOre.bounds.field_72337_e, resultOre.bounds.field_72334_f, r, g, b, a, buffer);
            }
        }
        tessellator.func_78381_a();
        if (!this.nonCulledResults.isEmpty()) {
            GlStateManager.func_179129_p();
            buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
            for (final ScanResultOre resultOre2 : this.nonCulledResults) {
                final Vec3d toResult2 = resultOre2.getPosition().func_178788_d(viewerEyes);
                final float lookDirDot2 = (float)lookVec.func_72430_b(toResult2.func_72432_b());
                final float sqLookDirDot2 = lookDirDot2 * lookDirDot2;
                final float sq2LookDirDot2 = sqLookDirDot2 * sqLookDirDot2;
                final float focusScale2 = MathHelper.func_76131_a(sq2LookDirDot2 * sq2LookDirDot2 + 0.005f, 0.5f, 1.0f);
                int color2;
                if (this.blockColors.containsKey(resultOre2.stateId)) {
                    color2 = this.blockColors.get(resultOre2.stateId);
                }
                else {
                    color2 = 4482764;
                }
                final float r2 = (color2 >> 16 & 0xFF) * 0.003921569f;
                final float g2 = (color2 >> 8 & 0xFF) * 0.003921569f;
                final float b2 = (color2 & 0xFF) * 0.003921569f;
                final float a2 = Math.max(0.13f, Math.max(0.25f, resultOre2.getAlphaOverride()) * focusScale2);
                AbstractScanResultProvider.drawCube(resultOre2.bounds.field_72340_a, resultOre2.bounds.field_72338_b, resultOre2.bounds.field_72339_c, resultOre2.bounds.field_72336_d, resultOre2.bounds.field_72337_e, resultOre2.bounds.field_72334_f, r2, g2, b2, a2, buffer);
            }
            tessellator.func_78381_a();
            GlStateManager.func_179089_o();
        }
        this.nonCulledResults.clear();
        GlStateManager.func_179121_F();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GlStateManager.func_179126_j();
        GlStateManager.func_179145_e();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void reset() {
        super.reset();
        final boolean scanCommon = false;
        this.scanFluids = scanCommon;
        this.scanRare = scanCommon;
        this.scanCommon = scanCommon;
        this.scanFilters.clear();
        final float n = 0.0f;
        this.sqOreRadius = n;
        this.sqRadius = n;
        final BlockPos blockPos = null;
        this.max = blockPos;
        this.min = blockPos;
        this.blocksPerTick = 0;
        final int x = 0;
        this.z = x;
        this.y = x;
        this.x = x;
        this.resultClusters.clear();
    }
    
    @SideOnly(Side.CLIENT)
    private static float computeRadius(final Collection<ItemStack> modules, final float radius) {
        boolean scanOres = false;
        boolean scanState = false;
        for (final ItemStack module : modules) {
            scanOres |= Items.isModuleOreCommon(module);
            scanOres |= Items.isModuleOreRare(module);
            scanState |= Items.isModuleBlock(module);
        }
        if (scanOres && scanState) {
            return radius * Math.max(0.25f, 0.5f);
        }
        if (scanOres) {
            return radius * 0.25f;
        }
        assert scanState;
        return radius * 0.5f;
    }
    
    @SideOnly(Side.CLIENT)
    private boolean tryAddToCluster(final BlockPos pos, final int stateId) {
        final BlockPos min = pos.func_177982_a(-1, -1, -1);
        final BlockPos max = pos.func_177982_a(1, 1, 1);
        ScanResultOre root = null;
        for (int y = min.func_177956_o(); y <= max.func_177956_o(); ++y) {
            for (int x = min.func_177958_n(); x <= max.func_177958_n(); ++x) {
                for (int z = min.func_177952_p(); z <= max.func_177952_p(); ++z) {
                    final BlockPos clusterPos = new BlockPos(x, y, z);
                    final ScanResultOre cluster = this.resultClusters.get(clusterPos);
                    if (cluster != null) {
                        if (stateId == cluster.stateId) {
                            if (root == null) {
                                root = cluster.getRoot();
                                root.add(pos);
                                this.resultClusters.put(pos, root);
                            }
                            else {
                                cluster.setRoot(root);
                            }
                        }
                    }
                }
            }
        }
        return root != null;
    }
    
    @SideOnly(Side.CLIENT)
    private boolean moveNext(final World world) {
        ++this.y;
        if (this.y > this.max.func_177956_o() || this.y >= world.func_72800_K()) {
            this.y = this.min.func_177956_o();
            ++this.x;
            if (this.x > this.max.func_177958_n()) {
                this.x = this.min.func_177958_n();
                ++this.z;
                if (this.z > this.max.func_177952_p()) {
                    this.blocksPerTick = 0;
                    return false;
                }
            }
        }
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    private void buildOreCache() {
        Scannable.getLog().info("Building block state lookup table...");
        final long start = System.currentTimeMillis();
        final TObjectIntMap<String> oreColorsByOreName = buildColorTable(Settings.oreColors);
        final TObjectIntMap<String> fluidColorsByFluidName = buildColorTable(Settings.fluidColors);
        final Set<String> oreNamesBlacklist = new HashSet<String>(Arrays.asList(Settings.getOreBlacklist()));
        final Set<String> oreNamesCommon = new HashSet<String>(Arrays.asList(Settings.getCommonOres()));
        final Set<String> oreNamesRare = new HashSet<String>(Arrays.asList(Settings.getRareOres()));
        final Set<String> stateDescsCommon = new HashSet<String>(Arrays.asList(Settings.getCommonStates()));
        final Set<String> stateDescsRare = new HashSet<String>(Arrays.asList(Settings.getRareStates()));
        final Set<String> fluidBlacklist = new HashSet<String>(Arrays.asList(Settings.getFluidBlacklist()));
        final Pattern pattern = Pattern.compile("^ore[A-Z].*$");
        for (final Block block : ForgeRegistries.BLOCKS.getValues()) {
            for (final IBlockState state : block.func_176194_O().func_177619_a()) {
                final int stateId = Block.func_176210_f(state);
                final ItemStack stack = BlockUtils.getItemStackFromState(state, null);
                if (!stack.func_190926_b()) {
                    final int[] ids = OreDictionary.getOreIDs(stack);
                    boolean isRare = false;
                    boolean isCommon = false;
                    for (final int id : ids) {
                        final String name = OreDictionary.getOreName(id);
                        if (oreNamesBlacklist.contains(name)) {
                            isRare = false;
                            isCommon = false;
                            break;
                        }
                        Label_0367: {
                            if (oreNamesCommon.contains(name)) {
                                isCommon = true;
                            }
                            else {
                                if (!oreNamesRare.contains(name) && !pattern.matcher(name).matches()) {
                                    break Label_0367;
                                }
                                isRare = true;
                            }
                            if (oreColorsByOreName.containsKey((Object)name)) {
                                this.blockColors.put(stateId, oreColorsByOreName.get((Object)name));
                            }
                        }
                    }
                    if (isCommon) {
                        this.oresCommon.set(stateId);
                    }
                    else {
                        if (!isRare) {
                            continue;
                        }
                        this.oresRare.set(stateId);
                    }
                }
            }
        }
        registerStates(stateDescsCommon, this.oresCommon);
        registerStates(stateDescsRare, this.oresRare);
        for (final Map.Entry<String, Fluid> entry : FluidRegistry.getRegisteredFluids().entrySet()) {
            final String fluidName = entry.getKey();
            if (fluidBlacklist.contains(fluidName)) {
                continue;
            }
            final Fluid fluid = entry.getValue();
            final Block block2 = fluid.getBlock();
            if (block2 == null) {
                continue;
            }
            final IBlockState state2 = block2.func_176223_P();
            final int stateId2 = Block.func_176210_f(state2);
            if (fluidColorsByFluidName.containsKey((Object)fluidName)) {
                this.blockColors.put(stateId2, fluidColorsByFluidName.get((Object)fluidName));
            }
            else {
                this.blockColors.put(stateId2, fluid.getColor());
            }
            this.fluids.set(stateId2);
        }
        Scannable.getLog().info("Built    block state lookup table in {} ms.", (Object)(System.currentTimeMillis() - start));
    }
    
    @SideOnly(Side.CLIENT)
    private static TObjectIntMap<String> buildColorTable(final String[] colorConfigs) {
        final TObjectIntMap<String> colors = (TObjectIntMap<String>)new TObjectIntHashMap();
        final Pattern pattern = Pattern.compile("^(?<name>[^\\s=]+)\\s*=\\s*0x(?<color>[a-fA-F0-9]+)$");
        for (final String colorConfig : colorConfigs) {
            final Matcher matcher = pattern.matcher(colorConfig.trim());
            if (!matcher.matches()) {
                Scannable.getLog().warn("Illegal color entry in settings: '{}'", (Object)colorConfig.trim());
            }
            else {
                final String name = matcher.group("name");
                final int color = Integer.parseInt(matcher.group("color"), 16);
                colors.put((Object)name, color);
            }
        }
        return colors;
    }
    
    private static void registerStates(final Set<String> stateDescs, final BitSet states) {
        for (final String stateDesc : stateDescs) {
            final IBlockState state = parseStateDesc(stateDesc);
            if (state != null) {
                final int stateId = Block.func_176210_f(state);
                states.set(stateId);
            }
        }
    }
    
    @Nullable
    private static IBlockState parseStateDesc(final String stateDesc) {
        final Matcher matcher = ScanResultProviderBlock.STATE_DESC_PATTERN.matcher(stateDesc);
        if (!matcher.matches()) {
            Scannable.getLog().warn("Failed parsing block state: {}", (Object)stateDesc);
            return null;
        }
        final String name = matcher.group("name").trim();
        final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(name));
        if (block == null || block == Blocks.field_150350_a) {
            return null;
        }
        IBlockState state = block.func_176223_P();
        final String serializedProperties = matcher.group("properties");
        if (serializedProperties != null) {
            final Collection<IProperty<?>> blockProperties = state.func_177227_a();
            final String[] split = serializedProperties.split(",");
            final int length = split.length;
            int i = 0;
        Label_0120:
            while (i < length) {
                final String serializedProperty = split[i];
                final String[] keyValuePair = serializedProperty.split("=");
                assert keyValuePair.length == 2;
                final String serializedKey = keyValuePair[0].trim();
                final String serializedValue = keyValuePair[1].trim();
                while (true) {
                    for (final IProperty property : blockProperties) {
                        if (Objects.equals(property.func_177701_a(), serializedKey)) {
                            final Comparable originalValue = state.func_177229_b(property);
                            while (!Objects.equals(property.func_177702_a(state.func_177229_b(property)), serializedValue)) {
                                state = state.func_177231_a(property);
                                if (Objects.equals(state.func_177229_b(property), originalValue)) {
                                    Scannable.getLog().warn("Cannot parse property value '{}' for property '{}' of block {}.", (Object)serializedValue, (Object)serializedKey, (Object)name);
                                    break;
                                }
                            }
                            ++i;
                            continue Label_0120;
                        }
                    }
                    Scannable.getLog().warn("Block {} has no property '{}'.", (Object)name, (Object)serializedKey);
                    continue;
                }
            }
        }
        return state;
    }
    
    static {
        INSTANCE = new ScanResultProviderBlock();
        STATE_DESC_PATTERN = Pattern.compile("(?<name>[^\\[]+)(?:\\[(?<properties>(?:[^,=\\]]+)=(?:[^,=\\]]+)(?:,(?:[^,=\\]]+)=(?:[^,=\\]]+))*)])?");
    }
    
    private static final class ScanFilter
    {
        private final IBlockState reference;
        private final List<IProperty> properties;
        
        private ScanFilter(final IBlockState state) {
            this.properties = new ArrayList<IProperty>();
            this.reference = state;
            for (final IProperty<?> property : state.func_177227_a()) {
                if (Objects.equals(property.func_177701_a(), "variant") || Objects.equals(property.func_177701_a(), "type") || Objects.equals(property.func_177701_a(), "ore") || Objects.equals(property.func_177701_a(), "oretype")) {
                    this.properties.add(property);
                }
            }
        }
        
        boolean matches(final IBlockState state) {
            if (this.reference.func_177230_c() != state.func_177230_c()) {
                return false;
            }
            if (this.properties.isEmpty()) {
                return true;
            }
            for (final IProperty property : this.properties) {
                if (!state.func_177227_a().contains(property)) {
                    continue;
                }
                if (!Objects.equals(state.func_177229_b(property), this.reference.func_177229_b(property))) {
                    return false;
                }
            }
            return true;
        }
    }
    
    private static final class ScanResultOre implements ScanResult
    {
        private final int stateId;
        private AxisAlignedBB bounds;
        @Nullable
        private ScanResultOre parent;
        private final float alphaOverride;
        
        ScanResultOre(final int stateId, final BlockPos pos, final float alphaOverride) {
            this.bounds = new AxisAlignedBB(pos);
            this.stateId = stateId;
            this.alphaOverride = alphaOverride;
        }
        
        ScanResultOre(final int stateId, final BlockPos pos) {
            this(stateId, pos, 0.0f);
        }
        
        float getAlphaOverride() {
            return this.alphaOverride;
        }
        
        boolean isRoot() {
            return this.parent == null;
        }
        
        ScanResultOre getRoot() {
            if (this.parent != null) {
                return this.parent.getRoot();
            }
            return this;
        }
        
        void setRoot(final ScanResultOre root) {
            if (this.parent != null) {
                this.parent.setRoot(root);
                return;
            }
            if (root == this) {
                return;
            }
            root.bounds = root.bounds.func_111270_a(this.bounds);
            this.parent = root;
        }
        
        void add(final BlockPos pos) {
            assert this.parent == null : "Trying to add to non-root node.";
            this.bounds = this.bounds.func_111270_a(new AxisAlignedBB(pos));
        }
        
        @Nullable
        @Override
        public AxisAlignedBB getRenderBounds() {
            return this.bounds;
        }
        
        @Override
        public Vec3d getPosition() {
            return this.bounds.func_189972_c();
        }
    }
}
