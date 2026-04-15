// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile.functional;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStone;
import net.minecraft.init.Blocks;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.api.subtile.RadiusDescriptor;
import vazkii.botania.common.Botania;
import vazkii.botania.api.BotaniaAPI;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.Item;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import net.minecraft.util.WeightedRandom;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import vazkii.botania.common.core.handler.ModSounds;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.block.Block;
import vazkii.botania.api.subtile.SubTileFunctional;

public class SubTileOrechid extends SubTileFunctional
{
    private static final int COST = 17500;
    private static final int COST_GOG = 700;
    private static final int DELAY = 100;
    private static final int DELAY_GOG = 2;
    private static final int RANGE = 5;
    private static final int RANGE_Y = 3;
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.supertile.func_145831_w().field_72995_K || this.redstoneSignal > 0 || !this.canOperate()) {
            return;
        }
        final int cost = this.getCost();
        if (this.mana >= cost && this.ticksExisted % this.getDelay() == 0) {
            final BlockPos coords = this.getCoordsToPut();
            if (coords != null) {
                final ItemStack stack = this.getOreToPut();
                if (!stack.func_190926_b()) {
                    final Block block = Block.func_149634_a(stack.func_77973_b());
                    final int meta = stack.func_77952_i();
                    this.supertile.func_145831_w().func_180501_a(coords, block.func_176203_a(meta), 3);
                    if (ConfigHandler.blockBreakParticles) {
                        this.supertile.func_145831_w().func_175718_b(2001, coords, Block.func_149682_b(block) + (meta << 12));
                    }
                    this.supertile.func_145831_w().func_184133_a((EntityPlayer)null, this.supertile.func_174877_v(), ModSounds.orechid, SoundCategory.BLOCKS, 2.0f, 1.0f);
                    this.mana -= cost;
                    this.sync();
                }
            }
        }
    }
    
    public ItemStack getOreToPut() {
        final List<WeightedRandom.Item> values = new ArrayList<WeightedRandom.Item>();
        final Map<String, Integer> map = this.getOreMap();
        for (final String s : map.keySet()) {
            values.add(new StringRandomItem(map.get(s), s));
        }
        final String ore = ((StringRandomItem)WeightedRandom.func_76271_a(this.supertile.func_145831_w().field_73012_v, (List)values)).s;
        final List<ItemStack> ores = (List<ItemStack>)OreDictionary.getOres(ore);
        for (final ItemStack stack : ores) {
            final Item item = stack.func_77973_b();
            if (!(item instanceof ItemBlock)) {
                continue;
            }
            return stack;
        }
        return this.getOreToPut();
    }
    
    private BlockPos getCoordsToPut() {
        final List<BlockPos> possibleCoords = new ArrayList<BlockPos>();
        for (final BlockPos pos : BlockPos.func_177980_a(this.getPos().func_177982_a(-5, -3, -5), this.getPos().func_177982_a(5, 3, 5))) {
            final IBlockState state = this.supertile.func_145831_w().func_180495_p(pos);
            if (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)this.supertile.func_145831_w(), pos, (Predicate)this.getReplaceMatcher())) {
                possibleCoords.add(pos);
            }
        }
        if (possibleCoords.isEmpty()) {
            return null;
        }
        return possibleCoords.get(this.supertile.func_145831_w().field_73012_v.nextInt(possibleCoords.size()));
    }
    
    public boolean canOperate() {
        return true;
    }
    
    public Map<String, Integer> getOreMap() {
        return BotaniaAPI.oreWeights;
    }
    
    public Predicate<IBlockState> getReplaceMatcher() {
        return (Predicate<IBlockState>)(state -> state.func_177230_c() == Blocks.field_150348_b && state.func_177229_b((IProperty)BlockStone.field_176247_a) == BlockStone.EnumType.STONE);
    }
    
    public int getCost() {
        return Botania.gardenOfGlassLoaded ? 700 : 17500;
    }
    
    public int getDelay() {
        return Botania.gardenOfGlassLoaded ? 2 : 100;
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 5);
    }
    
    @Override
    public boolean acceptsRedstone() {
        return true;
    }
    
    @Override
    public int getColor() {
        return 8487297;
    }
    
    @Override
    public int getMaxMana() {
        return this.getCost();
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.orechid;
    }
    
    private static class StringRandomItem extends WeightedRandom.Item
    {
        public final String s;
        
        public StringRandomItem(final int par1, final String s) {
            super(par1);
            this.s = s;
        }
    }
}
