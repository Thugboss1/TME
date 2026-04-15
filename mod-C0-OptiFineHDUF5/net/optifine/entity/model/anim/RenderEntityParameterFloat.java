// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.entity.model.anim;

import net.optifine.expr.IExpressionFloat;

public enum RenderEntityParameterFloat implements IExpressionFloat
{
    LIMB_SWING("limb_swing"), 
    LIMB_SWING_SPEED("limb_speed"), 
    AGE("age"), 
    HEAD_YAW("head_yaw"), 
    HEAD_PITCH("head_pitch"), 
    SCALE("scale"), 
    HEALTH("health"), 
    HURT_TIME("hurt_time"), 
    IDLE_TIME("idle_time"), 
    MAX_HEALTH("max_health"), 
    MOVE_FORWARD("move_forward"), 
    MOVE_STRAFING("move_strafing"), 
    PARTIAL_TICKS("partial_ticks"), 
    POS_X("pos_x"), 
    POS_Y("pos_Y"), 
    POS_Z("pos_Z"), 
    REVENGE_TIME("revenge_time"), 
    SWING_PROGRESS("swing_progress");
    
    private String name;
    private bzf renderManager;
    private static final RenderEntityParameterFloat[] VALUES;
    
    private RenderEntityParameterFloat(final String name) {
        this.name = name;
        this.renderManager = bib.z().ac();
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public float eval() {
        final bzg render = this.renderManager.renderRender;
        if (render == null) {
            return 0.0f;
        }
        Label_0245: {
            if (render instanceof caa) {
                final caa rlb = (caa)render;
                switch (this) {
                    case LIMB_SWING: {
                        return rlb.renderLimbSwing;
                    }
                    case LIMB_SWING_SPEED: {
                        return rlb.renderLimbSwingAmount;
                    }
                    case AGE: {
                        return rlb.renderAgeInTicks;
                    }
                    case HEAD_YAW: {
                        return rlb.renderHeadYaw;
                    }
                    case HEAD_PITCH: {
                        return rlb.renderHeadPitch;
                    }
                    case SCALE: {
                        return rlb.renderScaleFactor;
                    }
                    default: {
                        final vp entity = rlb.renderEntity;
                        if (entity == null) {
                            return 0.0f;
                        }
                        switch (this) {
                            case HEALTH: {
                                return entity.cd();
                            }
                            case HURT_TIME: {
                                return (float)entity.ay;
                            }
                            case IDLE_TIME: {
                                return (float)entity.bW();
                            }
                            case MAX_HEALTH: {
                                return entity.cj();
                            }
                            case MOVE_FORWARD: {
                                return entity.bf;
                            }
                            case MOVE_STRAFING: {
                                return entity.be;
                            }
                            case POS_X: {
                                return (float)entity.p;
                            }
                            case POS_Y: {
                                return (float)entity.q;
                            }
                            case POS_Z: {
                                return (float)entity.r;
                            }
                            case REVENGE_TIME: {
                                return (float)entity.bT();
                            }
                            case SWING_PROGRESS: {
                                return entity.l(rlb.renderPartialTicks);
                            }
                            default: {
                                break Label_0245;
                            }
                        }
                        break;
                    }
                }
            }
        }
        return 0.0f;
    }
    
    public static RenderEntityParameterFloat parse(final String str) {
        if (str == null) {
            return null;
        }
        for (int i = 0; i < RenderEntityParameterFloat.VALUES.length; ++i) {
            final RenderEntityParameterFloat type = RenderEntityParameterFloat.VALUES[i];
            if (type.getName().equals(str)) {
                return type;
            }
        }
        return null;
    }
    
    static {
        VALUES = values();
    }
}
