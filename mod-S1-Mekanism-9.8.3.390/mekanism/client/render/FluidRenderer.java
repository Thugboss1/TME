// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render;

import net.minecraft.block.Block;
import mekanism.common.content.tank.SynchronizedTankData;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.FluidStack;
import java.util.HashMap;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.init.Blocks;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.client.renderer.GlStateManager;
import mekanism.api.Coord4D;
import java.util.Map;

public final class FluidRenderer
{
    private static final int BLOCK_STAGES = 1000;
    private static Map<RenderData, MekanismRenderer.DisplayInteger[]> cachedCenterFluids;
    private static Map<ValveRenderData, MekanismRenderer.DisplayInteger> cachedValveFluids;
    
    public static void translateToOrigin(final Coord4D origin) {
        GlStateManager.func_179109_b((float)getX(origin.x), (float)getY(origin.y), (float)getZ(origin.z));
    }
    
    public static int getStages(final RenderData data) {
        return data.height * 1000;
    }
    
    public static MekanismRenderer.DisplayInteger getTankDisplay(final RenderData data) {
        return getTankDisplay(data, 1.0);
    }
    
    public static MekanismRenderer.DisplayInteger getTankDisplay(final RenderData data, final double scale) {
        int maxStages = getStages(data);
        int stage = Math.min(maxStages, (int)(scale * maxStages));
        MekanismRenderer.DisplayInteger[] cachedCenter;
        if (FluidRenderer.cachedCenterFluids.containsKey(data)) {
            cachedCenter = FluidRenderer.cachedCenterFluids.get(data);
            if (cachedCenter[stage] != null) {
                return cachedCenter[stage];
            }
        }
        else {
            FluidRenderer.cachedCenterFluids.put(data, cachedCenter = new MekanismRenderer.DisplayInteger[maxStages + 1]);
        }
        if (maxStages == 0) {
            stage = (maxStages = 1);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = data.fluidType.getFluid().getBlock();
        if (toReturn.baseBlock == null) {
            toReturn.baseBlock = FluidRegistry.WATER.getBlock();
        }
        toReturn.setTexture(MekanismRenderer.getFluidTexture(data.fluidType, MekanismRenderer.FluidType.STILL));
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        cachedCenter[stage] = display;
        if (data.fluidType.getFluid().getStill(data.fluidType) != null) {
            toReturn.minX = 0.01;
            toReturn.minY = 0.01;
            toReturn.minZ = 0.01;
            toReturn.maxX = data.length - 0.01;
            toReturn.maxY = stage / (float)maxStages * data.height - 0.01;
            toReturn.maxZ = data.width - 0.01;
            MekanismRenderer.renderObject(toReturn);
        }
        MekanismRenderer.DisplayInteger.endList();
        return display;
    }
    
    public static MekanismRenderer.DisplayInteger getValveDisplay(final ValveRenderData data) {
        if (FluidRenderer.cachedValveFluids.containsKey(data)) {
            return FluidRenderer.cachedValveFluids.get(data);
        }
        final MekanismRenderer.Model3D toReturn = new MekanismRenderer.Model3D();
        toReturn.baseBlock = (Block)Blocks.field_150355_j;
        MekanismRenderer.prepFlowing(toReturn, data.fluidType);
        final MekanismRenderer.DisplayInteger display = MekanismRenderer.DisplayInteger.createAndStart();
        FluidRenderer.cachedValveFluids.put(data, display);
        switch (data.side) {
            case DOWN: {
                toReturn.minX = 0.3;
                toReturn.minY = 1.01;
                toReturn.minZ = 0.3;
                toReturn.maxX = 0.7;
                toReturn.maxY = 1.5;
                toReturn.maxZ = 0.7;
                break;
            }
            case UP: {
                toReturn.minX = 0.3;
                toReturn.minY = -data.height - 0.01;
                toReturn.minZ = 0.3;
                toReturn.maxX = 0.7;
                toReturn.maxY = -0.01;
                toReturn.maxZ = 0.7;
                break;
            }
            case NORTH: {
                toReturn.minX = 0.3;
                toReturn.minY = -getValveFluidHeight(data) + 0.01;
                toReturn.minZ = 1.02;
                toReturn.maxX = 0.7;
                toReturn.maxY = 0.7;
                toReturn.maxZ = 1.4;
                break;
            }
            case SOUTH: {
                toReturn.minX = 0.3;
                toReturn.minY = -getValveFluidHeight(data) + 0.01;
                toReturn.minZ = -0.4;
                toReturn.maxX = 0.7;
                toReturn.maxY = 0.7;
                toReturn.maxZ = -0.02;
                break;
            }
            case WEST: {
                toReturn.minX = 1.02;
                toReturn.minY = -getValveFluidHeight(data) + 0.01;
                toReturn.minZ = 0.3;
                toReturn.maxX = 1.4;
                toReturn.maxY = 0.7;
                toReturn.maxZ = 0.7;
                break;
            }
            case EAST: {
                toReturn.minX = -0.4;
                toReturn.minY = -getValveFluidHeight(data) + 0.01;
                toReturn.minZ = 0.3;
                toReturn.maxX = -0.02;
                toReturn.maxY = 0.7;
                toReturn.maxZ = 0.7;
                break;
            }
        }
        if (data.fluidType.getFluid().getFlowing(data.fluidType) != null) {
            MekanismRenderer.renderObject(toReturn);
        }
        MekanismRenderer.DisplayInteger.endList();
        return display;
    }
    
    private static int getValveFluidHeight(final ValveRenderData data) {
        return data.valveLocation.y - data.location.y;
    }
    
    private static double getX(final int x) {
        return x - TileEntityRendererDispatcher.field_147554_b;
    }
    
    private static double getY(final int y) {
        return y - TileEntityRendererDispatcher.field_147555_c;
    }
    
    private static double getZ(final int z) {
        return z - TileEntityRendererDispatcher.field_147552_d;
    }
    
    public static void resetDisplayInts() {
        FluidRenderer.cachedCenterFluids.clear();
        FluidRenderer.cachedValveFluids.clear();
    }
    
    static {
        FluidRenderer.cachedCenterFluids = new HashMap<RenderData, MekanismRenderer.DisplayInteger[]>();
        FluidRenderer.cachedValveFluids = new HashMap<ValveRenderData, MekanismRenderer.DisplayInteger>();
    }
    
    public static class RenderData
    {
        public Coord4D location;
        public int height;
        public int length;
        public int width;
        public FluidStack fluidType;
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + this.location.hashCode();
            code = 31 * code + this.height;
            code = 31 * code + this.length;
            code = 31 * code + this.width;
            code = 31 * code + this.fluidType.getFluid().getName().hashCode();
            code = 31 * code + ((this.fluidType.tag != null) ? this.fluidType.tag.hashCode() : 0);
            return code;
        }
        
        @Override
        public boolean equals(final Object data) {
            return data instanceof RenderData && ((RenderData)data).height == this.height && ((RenderData)data).length == this.length && ((RenderData)data).width == this.width && ((RenderData)data).fluidType.isFluidEqual(this.fluidType);
        }
    }
    
    public static class ValveRenderData extends RenderData
    {
        public EnumFacing side;
        public Coord4D valveLocation;
        
        public static ValveRenderData get(final RenderData renderData, final SynchronizedTankData.ValveData valveData) {
            final ValveRenderData data = new ValveRenderData();
            data.location = renderData.location;
            data.height = renderData.height;
            data.length = renderData.length;
            data.width = renderData.width;
            data.fluidType = renderData.fluidType;
            data.side = valveData.side;
            data.valveLocation = valveData.location;
            return data;
        }
        
        @Override
        public boolean equals(final Object data) {
            return data instanceof ValveRenderData && super.equals(data) && ((ValveRenderData)data).side.equals((Object)this.side);
        }
        
        @Override
        public int hashCode() {
            int code = 1;
            code = 31 * code + super.hashCode();
            code = 31 * code + this.side.ordinal();
            code = 31 * code + this.valveLocation.hashCode();
            return code;
        }
    }
}
