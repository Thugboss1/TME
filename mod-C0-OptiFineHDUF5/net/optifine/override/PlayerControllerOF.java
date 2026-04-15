// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.override;

public class PlayerControllerOF extends bsa
{
    private boolean acting;
    private et lastClickBlockPos;
    private vg lastClickEntity;
    
    public PlayerControllerOF(final bib mcIn, final brz netHandler) {
        super(mcIn, netHandler);
        this.acting = false;
        this.lastClickBlockPos = null;
        this.lastClickEntity = null;
    }
    
    public boolean a(final et loc, final fa face) {
        this.acting = true;
        this.lastClickBlockPos = loc;
        final boolean res = super.a(loc, face);
        this.acting = false;
        return res;
    }
    
    public boolean b(final et posBlock, final fa directionFacing) {
        this.acting = true;
        this.lastClickBlockPos = posBlock;
        final boolean res = super.b(posBlock, directionFacing);
        this.acting = false;
        return res;
    }
    
    public ud a(final aed player, final amu worldIn, final ub hand) {
        this.acting = true;
        final ud res = super.a(player, worldIn, hand);
        this.acting = false;
        return res;
    }
    
    public ud a(final bud player, final bsb worldIn, final et pos, final fa facing, final bhe vec, final ub hand) {
        this.acting = true;
        this.lastClickBlockPos = pos;
        final ud res = super.a(player, worldIn, pos, facing, vec, hand);
        this.acting = false;
        return res;
    }
    
    public ud a(final aed player, final vg target, final ub hand) {
        this.lastClickEntity = target;
        return super.a(player, target, hand);
    }
    
    public ud a(final aed player, final vg target, final bhc ray, final ub hand) {
        this.lastClickEntity = target;
        return super.a(player, target, ray, hand);
    }
    
    public boolean isActing() {
        return this.acting;
    }
    
    public et getLastClickBlockPos() {
        return this.lastClickBlockPos;
    }
    
    public vg getLastClickEntity() {
        return this.lastClickEntity;
    }
}
