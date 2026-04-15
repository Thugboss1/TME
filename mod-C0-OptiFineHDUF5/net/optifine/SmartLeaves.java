// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.model.ModelUtils;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class SmartLeaves
{
    private static cfy modelLeavesCullAcacia;
    private static cfy modelLeavesCullBirch;
    private static cfy modelLeavesCullDarkOak;
    private static cfy modelLeavesCullJungle;
    private static cfy modelLeavesCullOak;
    private static cfy modelLeavesCullSpruce;
    private static List generalQuadsCullAcacia;
    private static List generalQuadsCullBirch;
    private static List generalQuadsCullDarkOak;
    private static List generalQuadsCullJungle;
    private static List generalQuadsCullOak;
    private static List generalQuadsCullSpruce;
    private static cfy modelLeavesDoubleAcacia;
    private static cfy modelLeavesDoubleBirch;
    private static cfy modelLeavesDoubleDarkOak;
    private static cfy modelLeavesDoubleJungle;
    private static cfy modelLeavesDoubleOak;
    private static cfy modelLeavesDoubleSpruce;
    
    public static cfy getLeavesModel(final cfy model, final awt stateIn) {
        if (!Config.isTreesSmart()) {
            return model;
        }
        final List generalQuads = model.a(stateIn, (fa)null, 0L);
        if (generalQuads == SmartLeaves.generalQuadsCullAcacia) {
            return SmartLeaves.modelLeavesDoubleAcacia;
        }
        if (generalQuads == SmartLeaves.generalQuadsCullBirch) {
            return SmartLeaves.modelLeavesDoubleBirch;
        }
        if (generalQuads == SmartLeaves.generalQuadsCullDarkOak) {
            return SmartLeaves.modelLeavesDoubleDarkOak;
        }
        if (generalQuads == SmartLeaves.generalQuadsCullJungle) {
            return SmartLeaves.modelLeavesDoubleJungle;
        }
        if (generalQuads == SmartLeaves.generalQuadsCullOak) {
            return SmartLeaves.modelLeavesDoubleOak;
        }
        if (generalQuads == SmartLeaves.generalQuadsCullSpruce) {
            return SmartLeaves.modelLeavesDoubleSpruce;
        }
        return model;
    }
    
    public static boolean isSameLeaves(final awt state1, final awt state2) {
        if (state1 == state2) {
            return true;
        }
        final aow block1 = state1.u();
        final aow block2 = state2.u();
        if (block1 != block2) {
            return false;
        }
        if (block1 instanceof asn) {
            return ((asr.a)state1.c((axj)asn.e)).equals((Object)state2.c((axj)asn.e));
        }
        return block1 instanceof asg && ((asr.a)state1.c((axj)asg.e)).equals((Object)state2.c((axj)asg.e));
    }
    
    public static void updateLeavesModels() {
        final List updatedTypes = new ArrayList();
        SmartLeaves.modelLeavesCullAcacia = getModelCull("acacia", updatedTypes);
        SmartLeaves.modelLeavesCullBirch = getModelCull("birch", updatedTypes);
        SmartLeaves.modelLeavesCullDarkOak = getModelCull("dark_oak", updatedTypes);
        SmartLeaves.modelLeavesCullJungle = getModelCull("jungle", updatedTypes);
        SmartLeaves.modelLeavesCullOak = getModelCull("oak", updatedTypes);
        SmartLeaves.modelLeavesCullSpruce = getModelCull("spruce", updatedTypes);
        SmartLeaves.generalQuadsCullAcacia = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullAcacia);
        SmartLeaves.generalQuadsCullBirch = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullBirch);
        SmartLeaves.generalQuadsCullDarkOak = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullDarkOak);
        SmartLeaves.generalQuadsCullJungle = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullJungle);
        SmartLeaves.generalQuadsCullOak = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullOak);
        SmartLeaves.generalQuadsCullSpruce = getGeneralQuadsSafe(SmartLeaves.modelLeavesCullSpruce);
        SmartLeaves.modelLeavesDoubleAcacia = getModelDoubleFace(SmartLeaves.modelLeavesCullAcacia);
        SmartLeaves.modelLeavesDoubleBirch = getModelDoubleFace(SmartLeaves.modelLeavesCullBirch);
        SmartLeaves.modelLeavesDoubleDarkOak = getModelDoubleFace(SmartLeaves.modelLeavesCullDarkOak);
        SmartLeaves.modelLeavesDoubleJungle = getModelDoubleFace(SmartLeaves.modelLeavesCullJungle);
        SmartLeaves.modelLeavesDoubleOak = getModelDoubleFace(SmartLeaves.modelLeavesCullOak);
        SmartLeaves.modelLeavesDoubleSpruce = getModelDoubleFace(SmartLeaves.modelLeavesCullSpruce);
        if (updatedTypes.size() > 0) {
            Config.dbg("Enable face culling: " + Config.arrayToString(updatedTypes.toArray()));
        }
    }
    
    private static List getGeneralQuadsSafe(final cfy model) {
        if (model == null) {
            return null;
        }
        return model.a((awt)null, (fa)null, 0L);
    }
    
    static cfy getModelCull(final String type, final List updatedTypes) {
        final cgc modelManager = Config.getModelManager();
        if (modelManager == null) {
            return null;
        }
        final nf locState = new nf("blockstates/" + type + "_leaves.json");
        if (Config.getDefiningResourcePack(locState) != Config.getDefaultResourcePack()) {
            return null;
        }
        final nf locModel = new nf("models/block/" + type + "_leaves.json");
        if (Config.getDefiningResourcePack(locModel) != Config.getDefaultResourcePack()) {
            return null;
        }
        final cgd mrl = new cgd(type + "_leaves", "normal");
        final cfy model = modelManager.a(mrl);
        if (model == null || model == modelManager.a()) {
            return null;
        }
        final List listGeneral = model.a((awt)null, (fa)null, 0L);
        if (listGeneral.size() == 0) {
            return model;
        }
        if (listGeneral.size() != 6) {
            return null;
        }
        for (final bvp quad : listGeneral) {
            final List listFace = model.a((awt)null, quad.e(), 0L);
            if (listFace.size() > 0) {
                return null;
            }
            listFace.add(quad);
        }
        listGeneral.clear();
        updatedTypes.add(type + "_leaves");
        return model;
    }
    
    private static cfy getModelDoubleFace(final cfy model) {
        if (model == null) {
            return null;
        }
        if (model.a((awt)null, (fa)null, 0L).size() > 0) {
            Config.warn("SmartLeaves: Model is not cube, general quads: " + model.a((awt)null, (fa)null, 0L).size() + ", model: " + model);
            return model;
        }
        final fa[] faces = fa.n;
        for (int i = 0; i < faces.length; ++i) {
            final fa face = faces[i];
            final List<bvp> quads = model.a((awt)null, face, 0L);
            if (quads.size() != 1) {
                Config.warn("SmartLeaves: Model is not cube, side: " + face + ", quads: " + quads.size() + ", model: " + model);
                return model;
            }
        }
        final cfy model2 = ModelUtils.duplicateModel(model);
        final List[] faceQuads = new List[faces.length];
        for (int j = 0; j < faces.length; ++j) {
            final fa face2 = faces[j];
            final List<bvp> quads2 = model2.a((awt)null, face2, 0L);
            final bvp quad = quads2.get(0);
            final bvp quad2 = new bvp((int[])quad.b().clone(), quad.d(), quad.e(), quad.a());
            final int[] vd = quad2.b();
            final int[] vd2 = vd.clone();
            final int step = vd.length / 4;
            System.arraycopy(vd, 0 * step, vd2, 3 * step, step);
            System.arraycopy(vd, 1 * step, vd2, 2 * step, step);
            System.arraycopy(vd, 2 * step, vd2, 1 * step, step);
            System.arraycopy(vd, 3 * step, vd2, 0 * step, step);
            System.arraycopy(vd2, 0, vd, 0, vd2.length);
            quads2.add(quad2);
        }
        return model2;
    }
    
    static {
        SmartLeaves.modelLeavesCullAcacia = null;
        SmartLeaves.modelLeavesCullBirch = null;
        SmartLeaves.modelLeavesCullDarkOak = null;
        SmartLeaves.modelLeavesCullJungle = null;
        SmartLeaves.modelLeavesCullOak = null;
        SmartLeaves.modelLeavesCullSpruce = null;
        SmartLeaves.generalQuadsCullAcacia = null;
        SmartLeaves.generalQuadsCullBirch = null;
        SmartLeaves.generalQuadsCullDarkOak = null;
        SmartLeaves.generalQuadsCullJungle = null;
        SmartLeaves.generalQuadsCullOak = null;
        SmartLeaves.generalQuadsCullSpruce = null;
        SmartLeaves.modelLeavesDoubleAcacia = null;
        SmartLeaves.modelLeavesDoubleBirch = null;
        SmartLeaves.modelLeavesDoubleDarkOak = null;
        SmartLeaves.modelLeavesDoubleJungle = null;
        SmartLeaves.modelLeavesDoubleOak = null;
        SmartLeaves.modelLeavesDoubleSpruce = null;
    }
}
