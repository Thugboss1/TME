// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.util.block;

import java.lang.reflect.Field;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import biomesoplenty.common.block.ISustainsPlantType;
import java.util.Iterator;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.minecraftforge.common.EnumPlantType;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import java.util.HashMap;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Map;
import biomesoplenty.api.block.IBlockPosQuery;

public class BlockQuery
{
    public static IBlockPosQuery anything;
    public static IBlockPosQuery nothing;
    public static final Map<String, IBlockPosQuery> predefined;
    private static Pattern nextTokenRegex;
    private static Pattern commaDelimitRegex;
    
    public static CompoundQueryBuilder buildAnd() {
        return new CompoundQueryBuilder(new BlockPosQueryAnd(new IBlockPosQuery[0]));
    }
    
    public static CompoundQueryBuilder buildOr() {
        return new CompoundQueryBuilder(new BlockPosQueryOr(new IBlockPosQuery[0]));
    }
    
    public static IBlockPosQuery parseQueryString(final String spec) throws BlockQueryParseException {
        final BlockPosQueryOr bmAny = new BlockPosQueryOr(new IBlockPosQuery[0]);
        final String[] split;
        final String[] subspecs = split = BlockQuery.commaDelimitRegex.split(spec);
        for (final String subspec : split) {
            bmAny.add(parseQueryStringSingle(subspec));
        }
        return bmAny.instance();
    }
    
    private static IBlockPosQuery parseQueryStringSingle(String spec) throws BlockQueryParseException {
        final BlockPosQueryAnd bmAll = new BlockPosQueryAnd(new IBlockPosQuery[0]);
        Matcher m = BlockQuery.nextTokenRegex.matcher(spec);
        while (spec.length() > 0) {
            m = BlockQuery.nextTokenRegex.matcher(spec);
            if (!m.find()) {
                throw new BlockQueryParseException("Syntax error in " + spec);
            }
            String token = m.group(0);
            spec = spec.substring(token.length());
            boolean negated = false;
            if (token.charAt(0) == '!') {
                negated = true;
                token = token.substring(1);
            }
            if (token.charAt(0) == '%') {
                bmAll.add(BlockQueryClass.of(token.substring(1), negated, false));
            }
            else if (token.charAt(0) == '$') {
                bmAll.add(BlockQueryClass.of(token.substring(1), negated, true));
            }
            else if (token.charAt(0) == '~') {
                bmAll.add(BlockQueryMaterial.of(token.substring(1), negated));
            }
            else if (token.charAt(0) == '[') {
                final String[] split;
                final String[] subtokens = split = BlockQuery.commaDelimitRegex.split(token.substring(1, token.length() - 1));
                for (final String subtoken : split) {
                    bmAll.add(BlockQueryProperty.of(subtoken, negated));
                }
            }
            else if (token.charAt(0) == '@') {
                final IBlockPosQuery bm = BlockQuery.predefined.get(token.substring(1));
                if (bm == null) {
                    throw new BlockQueryParseException("No predefined query named " + token.substring(1));
                }
                bmAll.add(negated ? new BlockPosQueryNot(bm) : bm);
            }
            else {
                bmAll.add(BlockQueryBlock.of(token, negated));
            }
        }
        return bmAll.instance();
    }
    
    static {
        BlockQuery.anything = new IBlockPosQuery() {
            @Override
            public boolean matches(final World world, final BlockPos pos) {
                return true;
            }
        };
        BlockQuery.nothing = new IBlockPosQuery() {
            @Override
            public boolean matches(final World world, final BlockPos pos) {
                return false;
            }
        };
        predefined = new HashMap<String, IBlockPosQuery>();
        BlockQuery.nextTokenRegex = Pattern.compile("^(!?([\\w:]+|\\%\\w+|\\$\\w+|~\\w+|\\[.+\\]|@\\w+))");
        BlockQuery.commaDelimitRegex = Pattern.compile("\\s*,\\s*");
    }
    
    public static class CompoundQueryBuilder
    {
        private ICompoundBlockPosQuery query;
        
        public CompoundQueryBuilder(final ICompoundBlockPosQuery query) {
            this.query = query;
        }
        
        public CompoundQueryBuilder add(final IBlockPosQuery a) {
            this.query.add(a);
            return this;
        }
        
        public CompoundQueryBuilder blocks(final Block... blocks) {
            return this.add(new BlockQueryBlock(blocks));
        }
        
        public CompoundQueryBuilder states(final IBlockState... states) {
            return this.add(new BlockQueryState(states));
        }
        
        public CompoundQueryBuilder blockClass(final Class<? extends Block> clazz) {
            return this.add(new BlockQueryClass(clazz));
        }
        
        public CompoundQueryBuilder materials(final Material... materials) {
            return this.add(new BlockQueryMaterial(materials));
        }
        
        public CompoundQueryBuilder withProperty(final String propName, final String... propValues) {
            return this.add(new BlockQueryProperty(propName, propValues));
        }
        
        public CompoundQueryBuilder not(final IBlockPosQuery query) {
            return this.add(new BlockPosQueryNot(query));
        }
        
        public CompoundQueryBuilder notBlocks(final Block... blocks) {
            return this.not(new BlockQueryBlock(blocks));
        }
        
        public CompoundQueryBuilder notStates(final IBlockState... states) {
            return this.not(new BlockQueryState(states));
        }
        
        public CompoundQueryBuilder notBlockClass(final Class<? extends Block> clazz) {
            return this.not(new BlockQueryClass(clazz));
        }
        
        public CompoundQueryBuilder notMaterial(final Material... materials) {
            return this.not(new BlockQueryMaterial(materials));
        }
        
        public CompoundQueryBuilder notWithProperty(final String propName, final String... propValues) {
            return this.not(new BlockQueryProperty(propName, propValues));
        }
        
        public CompoundQueryBuilder withAltitudeBetween(final int a, final int b) {
            return this.add(new BlockPosQueryAltitude(a, b));
        }
        
        public CompoundQueryBuilder byWater() {
            return this.add(BlockQueries.hasWater);
        }
        
        public CompoundQueryBuilder withAirAbove() {
            return this.add(BlockQueries.airAbove);
        }
        
        public CompoundQueryBuilder withAirBelow() {
            return this.add(BlockQueries.airBelow);
        }
        
        public CompoundQueryBuilder withLightAboveAtLeast(final int a) {
            return this.add(new BlockPosQueryLightAboveAtLeast(a));
        }
        
        public CompoundQueryBuilder withLightAboveNoMoreThan(final int a) {
            return this.add(new BlockPosQueryLightAboveNoMoreThan(a));
        }
        
        public CompoundQueryBuilder sustainsPlant(final EnumPlantType plantType) {
            return this.add(new BlockPosQuerySustainsPlantType(plantType));
        }
        
        public IBlockPosQuery create() {
            return this.query.instance();
        }
    }
    
    public static class BlockPosQueryOr implements ICompoundBlockPosQuery
    {
        private ArrayList<IBlockPosQuery> children;
        
        public BlockPosQueryOr(final IBlockPosQuery... children) {
            this.children = new ArrayList<IBlockPosQuery>(Arrays.asList(children));
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            for (final IBlockPosQuery child : this.children) {
                if (child.matches(world, pos)) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public void add(final IBlockPosQuery child) {
            if (child != null) {
                this.children.add(child);
            }
        }
        
        @Override
        public IBlockPosQuery instance() {
            return (this.children.size() == 0) ? BlockQuery.anything : ((this.children.size() == 1) ? this.children.get(0) : this);
        }
    }
    
    public static class BlockPosQueryAnd implements ICompoundBlockPosQuery
    {
        private ArrayList<IBlockPosQuery> children;
        
        public BlockPosQueryAnd(final IBlockPosQuery... children) {
            this.children = new ArrayList<IBlockPosQuery>(Arrays.asList(children));
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            for (final IBlockPosQuery child : this.children) {
                if (!child.matches(world, pos)) {
                    return false;
                }
            }
            return true;
        }
        
        @Override
        public void add(final IBlockPosQuery child) {
            if (child != null) {
                this.children.add(child);
            }
        }
        
        @Override
        public IBlockPosQuery instance() {
            return (this.children.size() == 0) ? BlockQuery.anything : ((this.children.size() == 1) ? this.children.get(0) : this);
        }
    }
    
    public static class BlockPosQueryNot implements IBlockPosQuery
    {
        IBlockPosQuery child;
        
        public BlockPosQueryNot(final IBlockPosQuery child) {
            this.child = child;
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return !this.child.matches(world, pos);
        }
    }
    
    public static class BlockPosQueryAltitude implements IBlockPosQuery
    {
        public int minHeight;
        public int maxHeight;
        
        public BlockPosQueryAltitude(final int minHeight, final int maxHeight) {
            this.minHeight = minHeight;
            this.maxHeight = maxHeight;
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return pos.func_177956_o() >= this.minHeight && pos.func_177956_o() <= this.maxHeight;
        }
    }
    
    public static class BlockPosQueryLightAboveAtLeast implements IBlockPosQuery
    {
        public int level;
        
        public BlockPosQueryLightAboveAtLeast(final int level) {
            this.level = level;
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return world.func_175699_k(pos.func_177984_a()) >= this.level || world.func_175678_i(pos.func_177984_a());
        }
    }
    
    public static class BlockPosQueryLightAboveNoMoreThan implements IBlockPosQuery
    {
        public int level;
        
        public BlockPosQueryLightAboveNoMoreThan(final int level) {
            this.level = level;
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return world.func_175699_k(pos.func_177984_a()) <= this.level;
        }
    }
    
    public static class BlockPosQuerySustainsPlantType implements IBlockPosQuery
    {
        private EnumPlantType plantType;
        
        public BlockPosQuerySustainsPlantType(final EnumPlantType plantType) {
            this.plantType = plantType;
        }
        
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            if (block instanceof ISustainsPlantType) {
                return ((ISustainsPlantType)block).canSustainPlantType((IBlockAccess)world, pos, this.plantType);
            }
            switch (this.plantType) {
                case Desert: {
                    return block == Blocks.field_150354_m || block == Blocks.field_150405_ch || block == Blocks.field_150406_ce || block == Blocks.field_150346_d || block == BOPBlocks.dirt || block == BOPBlocks.white_sand;
                }
                case Nether: {
                    return block == Blocks.field_150425_aM || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_NETHERRACK);
                }
                case Crop: {
                    return block == Blocks.field_150458_ak || block == BOPBlocks.farmland_0 || block == BOPBlocks.farmland_1;
                }
                case Cave: {
                    return block.isSideSolid(state, (IBlockAccess)world, pos, EnumFacing.UP);
                }
                case Plains: {
                    return block == Blocks.field_150349_c || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SILTY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.DAISY) || block == Blocks.field_150346_d || block == BOPBlocks.dirt || block == Blocks.field_150458_ak || block == BOPBlocks.farmland_0 || block == BOPBlocks.farmland_1 || block == Blocks.field_150391_bh;
                }
                case Water: {
                    return state.func_185904_a() == Material.field_151586_h && (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0;
                }
                case Beach: {
                    final boolean isBeach = block == Blocks.field_150349_c || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SILTY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY) || state == BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.DAISY) || block == Blocks.field_150346_d || block == BOPBlocks.dirt || block == BOPBlocks.white_sand || block == Blocks.field_150354_m || block == Blocks.field_150391_bh;
                    final boolean hasWater = world.func_180495_p(pos.func_177974_f()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177976_e()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177978_c()).func_185904_a() == Material.field_151586_h || world.func_180495_p(pos.func_177968_d()).func_185904_a() == Material.field_151586_h;
                    return isBeach && hasWater;
                }
                default: {
                    return false;
                }
            }
        }
    }
    
    public abstract static class BlockQueryBase implements IBlockQuery
    {
        @Override
        public boolean matches(final World world, final BlockPos pos) {
            return this.matches(world.func_180495_p(pos));
        }
    }
    
    public static class BlockQueryNot extends BlockQueryBase
    {
        IBlockQuery child;
        
        public BlockQueryNot(final IBlockQuery child) {
            this.child = child;
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            return !this.child.matches(state);
        }
    }
    
    public static class BlockQueryBlock extends BlockQueryBase
    {
        private Set<Block> blocks;
        
        public BlockQueryBlock(final Block... blocks) {
            this.blocks = Sets.newHashSet((Object[])blocks);
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            return this.blocks.contains(state.func_177230_c());
        }
        
        public static IBlockQuery of(final String blockName, final boolean negated) throws BlockQueryParseException {
            final Block block = Block.func_149684_b(blockName);
            if (block == null) {
                throw new BlockQueryParseException("No block called " + blockName);
            }
            final IBlockQuery bm = new BlockQueryBlock(new Block[] { block });
            return negated ? new BlockQueryNot(bm) : bm;
        }
    }
    
    public static class BlockQueryState extends BlockQueryBase
    {
        private Set<IBlockState> states;
        
        public BlockQueryState(final IBlockState... states) {
            this.states = Sets.newHashSet((Object[])states);
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            return this.states.contains(state);
        }
    }
    
    public static class BlockQueryClass extends BlockQueryBase
    {
        public static String[] packages;
        private Class<? extends Block> clazz;
        private boolean strict;
        
        public BlockQueryClass(final Class<? extends Block> clazz) {
            this(clazz, false);
        }
        
        public BlockQueryClass(final Class<? extends Block> clazz, final boolean strict) {
            this.clazz = clazz;
            this.strict = strict;
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            return this.strict ? (state.func_177230_c().getClass() == this.clazz) : this.clazz.isInstance(state.func_177230_c());
        }
        
        public static IBlockQuery of(final String className, final boolean negated, final boolean strict) throws BlockQueryParseException {
            for (final String packageName : BlockQueryClass.packages) {
                Label_0097: {
                    Class clazz;
                    try {
                        clazz = Class.forName(packageName + className);
                    }
                    catch (final Exception e) {
                        break Label_0097;
                    }
                    if (Block.class.isAssignableFrom(clazz)) {
                        final IBlockQuery bm = new BlockQueryClass(clazz, strict);
                        return negated ? new BlockQueryNot(bm) : bm;
                    }
                }
            }
            throw new BlockQueryParseException("No class found extending from Block called " + className);
        }
        
        static {
            BlockQueryClass.packages = new String[] { "", "biomesoplenty.common.block.", "net.minecraft.block." };
        }
    }
    
    public static class BlockQueryProperty extends BlockQueryBase
    {
        private static Pattern propertyNameValueRegex;
        private String propName;
        private String[] propValues;
        
        public BlockQueryProperty(final String propName, final String... propValues) {
            this.propName = propName;
            this.propValues = propValues;
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            final ImmutableMap properties = state.func_177228_b();
            for (final Object property : properties.keySet()) {
                if (((IProperty)property).func_177701_a().equalsIgnoreCase(this.propName)) {
                    final String thisPropValue = properties.get(property).toString();
                    for (final String value : this.propValues) {
                        if (thisPropValue.equalsIgnoreCase(value)) {
                            return true;
                        }
                    }
                    return false;
                }
            }
            return false;
        }
        
        public static IBlockQuery of(final String nameValuePair, final boolean negated) throws BlockQueryParseException {
            final Matcher m = BlockQueryProperty.propertyNameValueRegex.matcher(nameValuePair);
            if (!m.find()) {
                throw new BlockQueryParseException("Syntax error in " + nameValuePair);
            }
            String propName = m.group(2);
            final String[] propValues = m.group(3).split("\\|");
            if (propName == null) {
                propName = "variant";
            }
            final IBlockQuery bm = new BlockQueryProperty(propName, propValues);
            return negated ? new BlockQueryNot(bm) : bm;
        }
        
        static {
            BlockQueryProperty.propertyNameValueRegex = Pattern.compile("^\\s*((\\w+)\\s*=\\s*)?([\\w\\|]+)\\s*$");
        }
    }
    
    public static class BlockQueryMaterial extends BlockQueryBase
    {
        private Set<Material> materials;
        
        public BlockQueryMaterial(final Material... materials) {
            this.materials = Sets.newHashSet((Object[])materials);
        }
        
        @Override
        public boolean matches(final IBlockState state) {
            return this.materials.contains(state.func_185904_a());
        }
        
        public static IBlockQuery of(final String materialName, final boolean negated) throws BlockQueryParseException {
            try {
                final Field f = Material.class.getField(materialName);
                final Object mat = f.get(null);
                if (mat instanceof Material) {
                    final IBlockQuery bm = new BlockQueryMaterial(new Material[] { (Material)mat });
                    return negated ? new BlockQueryNot(bm) : bm;
                }
            }
            catch (final Exception ex) {}
            throw new BlockQueryParseException("No block material found called " + materialName);
        }
    }
    
    public static class BlockQueryParseException extends Exception
    {
        public BlockQueryParseException(final String message) {
            super(message);
        }
    }
    
    public interface IBlockQuery extends IBlockPosQuery
    {
        boolean matches(final IBlockState p0);
    }
    
    public interface ICompoundBlockPosQuery extends IBlockPosQuery
    {
        void add(final IBlockPosQuery p0);
        
        IBlockPosQuery instance();
    }
}
