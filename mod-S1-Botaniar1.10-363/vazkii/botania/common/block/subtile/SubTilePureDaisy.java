// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block.subtile;

import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraft.nbt.NBTTagCompound;
import vazkii.botania.api.subtile.RadiusDescriptor;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.recipe.RecipePureDaisy;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.common.Botania;
import net.minecraft.util.math.Vec3i;
import java.util.Arrays;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.api.subtile.SubTileEntity;

public class SubTilePureDaisy extends SubTileEntity
{
    private static final String TAG_POSITION = "position";
    private static final String TAG_TICKS_REMAINING = "ticksRemaining";
    private static final int UPDATE_ACTIVE_EVENT = 0;
    private static final int RECIPE_COMPLETE_EVENT = 1;
    private static final BlockPos[] POSITIONS;
    private int positionAt;
    private final int[] ticksRemaining;
    private int activePositions;
    
    public SubTilePureDaisy() {
        this.positionAt = 0;
        this.ticksRemaining = new int[SubTilePureDaisy.POSITIONS.length];
        this.activePositions = 0;
        Arrays.fill(this.ticksRemaining, -1);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.getWorld().field_72995_K) {
            for (int i = 0; i < SubTilePureDaisy.POSITIONS.length; ++i) {
                if ((this.activePositions >>> i & 0x1) > 0) {
                    final BlockPos coords = this.getPos().func_177971_a((Vec3i)SubTilePureDaisy.POSITIONS[i]);
                    Botania.proxy.sparkleFX(coords.func_177958_n() + Math.random(), coords.func_177956_o() + Math.random(), coords.func_177952_p() + Math.random(), 1.0f, 1.0f, 1.0f, (float)Math.random(), 5);
                }
            }
            return;
        }
        ++this.positionAt;
        if (this.positionAt == SubTilePureDaisy.POSITIONS.length) {
            this.positionAt = 0;
        }
        final BlockPos acoords = SubTilePureDaisy.POSITIONS[this.positionAt];
        final BlockPos coords = this.supertile.func_174877_v().func_177971_a((Vec3i)acoords);
        final World world = this.supertile.func_145831_w();
        if (!world.func_175623_d(coords)) {
            world.field_72984_F.func_76320_a("findRecipe");
            final RecipePureDaisy recipe = this.findRecipe(coords);
            world.field_72984_F.func_76319_b();
            if (recipe != null) {
                if (this.ticksRemaining[this.positionAt] == -1) {
                    this.ticksRemaining[this.positionAt] = recipe.getTime();
                }
                final int[] ticksRemaining = this.ticksRemaining;
                final int positionAt = this.positionAt;
                --ticksRemaining[positionAt];
                if (this.ticksRemaining[this.positionAt] <= 0) {
                    this.ticksRemaining[this.positionAt] = -1;
                    if (recipe.set(world, coords, this)) {
                        world.func_175641_c(this.getPos(), this.supertile.func_145838_q(), 1, this.positionAt);
                        if (ConfigHandler.blockBreakParticles) {
                            this.supertile.func_145831_w().func_175718_b(2001, coords, Block.func_176210_f(recipe.getOutputState()));
                        }
                    }
                }
            }
            else {
                this.ticksRemaining[this.positionAt] = -1;
            }
        }
        else {
            this.ticksRemaining[this.positionAt] = -1;
        }
        this.updateActivePositions();
    }
    
    private void updateActivePositions() {
        int newActivePositions = 0;
        for (int i = 0; i < this.ticksRemaining.length; ++i) {
            if (this.ticksRemaining[i] > -1) {
                newActivePositions |= 1 << i;
            }
        }
        if (newActivePositions != this.activePositions) {
            this.getWorld().func_175641_c(this.getPos(), this.supertile.func_145838_q(), 0, newActivePositions);
        }
    }
    
    private RecipePureDaisy findRecipe(final BlockPos coords) {
        final IBlockState state = this.getWorld().func_180495_p(coords);
        for (final RecipePureDaisy recipe : BotaniaAPI.pureDaisyRecipes) {
            if (recipe.matches(this.getWorld(), coords, this, state)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public boolean receiveClientEvent(final int type, final int param) {
        switch (type) {
            case 0: {
                this.activePositions = param;
                return true;
            }
            case 1: {
                if (this.getWorld().field_72995_K) {
                    final BlockPos coords = this.getPos().func_177971_a((Vec3i)SubTilePureDaisy.POSITIONS[param]);
                    for (int i = 0; i < 25; ++i) {
                        final double x = coords.func_177958_n() + Math.random();
                        final double y = coords.func_177956_o() + Math.random() + 0.5;
                        final double z = coords.func_177952_p() + Math.random();
                        Botania.proxy.wispFX(x, y, z, 1.0f, 1.0f, 1.0f, (float)Math.random() / 2.0f);
                    }
                }
                return true;
            }
            default: {
                return super.receiveClientEvent(type, param);
            }
        }
    }
    
    @Override
    public RadiusDescriptor getRadius() {
        return new RadiusDescriptor.Square(this.toBlockPos(), 1);
    }
    
    @Override
    public void readFromPacketNBT(final NBTTagCompound cmp) {
        this.positionAt = cmp.func_74762_e("position");
        if (this.supertile.func_145831_w() != null && !this.supertile.func_145831_w().field_72995_K) {
            for (int i = 0; i < this.ticksRemaining.length; ++i) {
                this.ticksRemaining[i] = cmp.func_74762_e("ticksRemaining" + i);
            }
        }
    }
    
    @Override
    public void writeToPacketNBT(final NBTTagCompound cmp) {
        cmp.func_74768_a("position", this.positionAt);
        for (int i = 0; i < this.ticksRemaining.length; ++i) {
            cmp.func_74768_a("ticksRemaining" + i, this.ticksRemaining[i]);
        }
    }
    
    @Override
    public LexiconEntry getEntry() {
        return LexiconData.pureDaisy;
    }
    
    static {
        POSITIONS = new BlockPos[] { new BlockPos(-1, 0, -1), new BlockPos(-1, 0, 0), new BlockPos(-1, 0, 1), new BlockPos(0, 0, 1), new BlockPos(1, 0, 1), new BlockPos(1, 0, 0), new BlockPos(1, 0, -1), new BlockPos(0, 0, -1) };
    }
}
