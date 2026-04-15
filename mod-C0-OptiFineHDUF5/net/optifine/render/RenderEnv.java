// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.render;

import java.util.ArrayList;
import net.optifine.model.ListQuadsOverlay;
import java.util.List;
import net.optifine.BlockPosM;
import java.util.BitSet;

public class RenderEnv
{
    private awt blockState;
    private et blockPos;
    private int blockId;
    private int metadata;
    private int breakingAnimation;
    private int smartLeaves;
    private float[] quadBounds;
    private BitSet boundsFlags;
    private bvo.b aoFace;
    private BlockPosM colorizerBlockPosM;
    private boolean[] borderFlags;
    private boolean[] borderFlags2;
    private boolean[] borderFlags3;
    private fa[] borderDirections;
    private List<bvp> listQuadsCustomizer;
    private List<bvp> listQuadsCtmMultipass;
    private bvp[] arrayQuadsCtm1;
    private bvp[] arrayQuadsCtm2;
    private bvp[] arrayQuadsCtm3;
    private bvp[] arrayQuadsCtm4;
    private bum regionRenderCacheBuilder;
    private ListQuadsOverlay[] listsQuadsOverlay;
    private boolean overlaysRendered;
    private static final int UNKNOWN = -1;
    private static final int FALSE = 0;
    private static final int TRUE = 1;
    
    public RenderEnv(final awt blockState, final et blockPos) {
        this.blockId = -1;
        this.metadata = -1;
        this.breakingAnimation = -1;
        this.smartLeaves = -1;
        this.quadBounds = new float[fa.n.length * 2];
        this.boundsFlags = new BitSet(3);
        this.aoFace = new bvo.b();
        this.colorizerBlockPosM = null;
        this.borderFlags = null;
        this.borderFlags2 = null;
        this.borderFlags3 = null;
        this.borderDirections = null;
        this.listQuadsCustomizer = new ArrayList<bvp>();
        this.listQuadsCtmMultipass = new ArrayList<bvp>();
        this.arrayQuadsCtm1 = new bvp[1];
        this.arrayQuadsCtm2 = new bvp[2];
        this.arrayQuadsCtm3 = new bvp[3];
        this.arrayQuadsCtm4 = new bvp[4];
        this.regionRenderCacheBuilder = null;
        this.listsQuadsOverlay = new ListQuadsOverlay[amm.values().length];
        this.overlaysRendered = false;
        this.blockState = blockState;
        this.blockPos = blockPos;
    }
    
    public void reset(final awt blockStateIn, final et blockPosIn) {
        if (this.blockState == blockStateIn && this.blockPos == blockPosIn) {
            return;
        }
        this.blockState = blockStateIn;
        this.blockPos = blockPosIn;
        this.blockId = -1;
        this.metadata = -1;
        this.breakingAnimation = -1;
        this.smartLeaves = -1;
        this.boundsFlags.clear();
    }
    
    public int getBlockId() {
        if (this.blockId < 0) {
            if (this.blockState instanceof awp) {
                final awp bsb = (awp)this.blockState;
                this.blockId = bsb.getBlockId();
            }
            else {
                this.blockId = aow.a(this.blockState.u());
            }
        }
        return this.blockId;
    }
    
    public int getMetadata() {
        if (this.metadata < 0) {
            if (this.blockState instanceof awp) {
                final awp bsb = (awp)this.blockState;
                this.metadata = bsb.getMetadata();
            }
            else {
                this.metadata = this.blockState.u().e(this.blockState);
            }
        }
        return this.metadata;
    }
    
    public float[] getQuadBounds() {
        return this.quadBounds;
    }
    
    public BitSet getBoundsFlags() {
        return this.boundsFlags;
    }
    
    public bvo.b getAoFace() {
        return this.aoFace;
    }
    
    public boolean isBreakingAnimation(final List listQuads) {
        if (this.breakingAnimation == -1 && listQuads.size() > 0) {
            if (listQuads.get(0) instanceof bvw) {
                this.breakingAnimation = 1;
            }
            else {
                this.breakingAnimation = 0;
            }
        }
        return this.breakingAnimation == 1;
    }
    
    public boolean isBreakingAnimation(final bvp quad) {
        if (this.breakingAnimation < 0) {
            if (quad instanceof bvw) {
                this.breakingAnimation = 1;
            }
            else {
                this.breakingAnimation = 0;
            }
        }
        return this.breakingAnimation == 1;
    }
    
    public boolean isBreakingAnimation() {
        return this.breakingAnimation == 1;
    }
    
    public awt getBlockState() {
        return this.blockState;
    }
    
    public BlockPosM getColorizerBlockPosM() {
        if (this.colorizerBlockPosM == null) {
            this.colorizerBlockPosM = new BlockPosM(0, 0, 0);
        }
        return this.colorizerBlockPosM;
    }
    
    public boolean[] getBorderFlags() {
        if (this.borderFlags == null) {
            this.borderFlags = new boolean[4];
        }
        return this.borderFlags;
    }
    
    public boolean[] getBorderFlags2() {
        if (this.borderFlags2 == null) {
            this.borderFlags2 = new boolean[4];
        }
        return this.borderFlags2;
    }
    
    public boolean[] getBorderFlags3() {
        if (this.borderFlags3 == null) {
            this.borderFlags3 = new boolean[4];
        }
        return this.borderFlags3;
    }
    
    public fa[] getBorderDirections() {
        if (this.borderDirections == null) {
            this.borderDirections = new fa[4];
        }
        return this.borderDirections;
    }
    
    public fa[] getBorderDirections(final fa dir0, final fa dir1, final fa dir2, final fa dir3) {
        final fa[] dirs = this.getBorderDirections();
        dirs[0] = dir0;
        dirs[1] = dir1;
        dirs[2] = dir2;
        dirs[3] = dir3;
        return dirs;
    }
    
    public boolean isSmartLeaves() {
        if (this.smartLeaves == -1) {
            if (Config.isTreesSmart() && this.blockState.u() instanceof arr) {
                this.smartLeaves = 1;
            }
            else {
                this.smartLeaves = 0;
            }
        }
        return this.smartLeaves == 1;
    }
    
    public List<bvp> getListQuadsCustomizer() {
        return this.listQuadsCustomizer;
    }
    
    public bvp[] getArrayQuadsCtm(final bvp quad) {
        this.arrayQuadsCtm1[0] = quad;
        return this.arrayQuadsCtm1;
    }
    
    public bvp[] getArrayQuadsCtm(final bvp quad0, final bvp quad1) {
        this.arrayQuadsCtm2[0] = quad0;
        this.arrayQuadsCtm2[1] = quad1;
        return this.arrayQuadsCtm2;
    }
    
    public bvp[] getArrayQuadsCtm(final bvp quad0, final bvp quad1, final bvp quad2) {
        this.arrayQuadsCtm3[0] = quad0;
        this.arrayQuadsCtm3[1] = quad1;
        this.arrayQuadsCtm3[2] = quad2;
        return this.arrayQuadsCtm3;
    }
    
    public bvp[] getArrayQuadsCtm(final bvp quad0, final bvp quad1, final bvp quad2, final bvp quad3) {
        this.arrayQuadsCtm4[0] = quad0;
        this.arrayQuadsCtm4[1] = quad1;
        this.arrayQuadsCtm4[2] = quad2;
        this.arrayQuadsCtm4[3] = quad3;
        return this.arrayQuadsCtm4;
    }
    
    public List<bvp> getListQuadsCtmMultipass(final bvp[] quads) {
        this.listQuadsCtmMultipass.clear();
        if (quads != null) {
            for (int i = 0; i < quads.length; ++i) {
                final bvp quad = quads[i];
                this.listQuadsCtmMultipass.add(quad);
            }
        }
        return this.listQuadsCtmMultipass;
    }
    
    public bum getRegionRenderCacheBuilder() {
        return this.regionRenderCacheBuilder;
    }
    
    public void setRegionRenderCacheBuilder(final bum regionRenderCacheBuilder) {
        this.regionRenderCacheBuilder = regionRenderCacheBuilder;
    }
    
    public ListQuadsOverlay getListQuadsOverlay(final amm layer) {
        ListQuadsOverlay list = this.listsQuadsOverlay[layer.ordinal()];
        if (list == null) {
            list = new ListQuadsOverlay();
            this.listsQuadsOverlay[layer.ordinal()] = list;
        }
        return list;
    }
    
    public boolean isOverlaysRendered() {
        return this.overlaysRendered;
    }
    
    public void setOverlaysRendered(final boolean overlaysRendered) {
        this.overlaysRendered = overlaysRendered;
    }
}
