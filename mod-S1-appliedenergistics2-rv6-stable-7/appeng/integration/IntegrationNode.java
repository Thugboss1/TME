// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration;

import appeng.core.AELog;
import appeng.api.exceptions.ModNotInstalledException;
import appeng.core.AEConfig;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.ModAPIManager;

final class IntegrationNode
{
    private final String displayName;
    private final String modID;
    private final IntegrationType type;
    private IntegrationStage state;
    private Throwable exception;
    private IIntegrationModule mod;
    
    IntegrationNode(final String displayName, final String modID, final IntegrationType type) {
        this.state = IntegrationStage.PRE_INIT;
        this.exception = null;
        this.mod = null;
        this.displayName = displayName;
        this.type = type;
        this.modID = modID;
    }
    
    @Override
    public String toString() {
        return this.getType().name() + ':' + this.getState().name();
    }
    
    boolean isActive() {
        if (this.getState() == IntegrationStage.PRE_INIT) {
            this.call(IntegrationStage.PRE_INIT);
        }
        return this.getState() != IntegrationStage.FAILED;
    }
    
    void call(final IntegrationStage stage) {
        if (this.getState() != IntegrationStage.FAILED) {
            if (this.getState().ordinal() > stage.ordinal()) {
                return;
            }
            try {
                switch (stage) {
                    case PRE_INIT: {
                        final ModAPIManager apiManager = ModAPIManager.INSTANCE;
                        boolean enabled = this.modID == null || Loader.isModLoaded(this.modID) || apiManager.hasAPI(this.modID);
                        AEConfig.instance().addCustomCategoryComment("ModIntegration", "Valid Values are 'AUTO', 'ON', or 'OFF' - defaults to 'AUTO' ; Suggested that you leave this alone unless your experiencing an issue, or wish to disable the integration for a reason.");
                        final String mode = AEConfig.instance().get("ModIntegration", this.displayName.replace(" ", ""), "AUTO").getString();
                        if (mode.toUpperCase().equals("ON")) {
                            enabled = true;
                        }
                        if (mode.toUpperCase().equals("OFF")) {
                            enabled = false;
                        }
                        if (enabled) {
                            (this.mod = this.type.createInstance()).preInit();
                            this.setState(IntegrationStage.INIT);
                            break;
                        }
                        throw new ModNotInstalledException(this.modID);
                    }
                    case INIT: {
                        this.mod.init();
                        this.setState(IntegrationStage.POST_INIT);
                        break;
                    }
                    case POST_INIT: {
                        this.mod.postInit();
                        this.setState(IntegrationStage.READY);
                        break;
                    }
                }
            }
            catch (final Throwable t) {
                this.exception = t;
                this.setState(IntegrationStage.FAILED);
            }
        }
        if (stage == IntegrationStage.POST_INIT) {
            if (this.getState() == IntegrationStage.FAILED) {
                AELog.info(this.displayName + " - Integration Disabled", new Object[0]);
                if (!(this.exception instanceof ModNotInstalledException)) {
                    AELog.integration(this.exception);
                }
            }
            else {
                AELog.info(this.displayName + " - Integration Enable", new Object[0]);
            }
        }
    }
    
    IntegrationType getType() {
        return this.type;
    }
    
    IntegrationStage getState() {
        return this.state;
    }
    
    private void setState(final IntegrationStage state) {
        this.state = state;
    }
}
