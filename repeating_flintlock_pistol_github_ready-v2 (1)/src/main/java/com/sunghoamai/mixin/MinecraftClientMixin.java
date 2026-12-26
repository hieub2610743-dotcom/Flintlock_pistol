package com.sunghoamai.mixin;

import com.sunghoamai.item.RepeatingFlintlockPistolItem;
import com.sunghoamai.network.ModNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Chặn hoàn toàn hành động mặc định của chuột trái & chuột phải khi cầm súng ở tay chính (1 tay)
 * hoặc cầm cả 2 tay chính & phụ (Dual-Wield):
 * - Chuột trái: gửi packet bắn súng (1 tay hoặc luân phiên 2 tay), không đánh tay/đào block.
 * - Giữ chuột trái: không phá block.
 * - Chuột phải: vô hiệu hoá hoàn toàn (không đặt block, không mở rương/cửa, không kích hoạt item tay phụ).
 */
@Mixin(MinecraftClient.class)
public class MinecraftClientMixin {

    @Shadow
    @Nullable
    public ClientPlayerEntity player;

    private boolean isHoldingPistolActive() {
        return this.player != null
                && (RepeatingFlintlockPistolItem.isHoldingPistolInMainHand(this.player)
                || RepeatingFlintlockPistolItem.isDualWielding(this.player));
    }

    @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
    private void sungHoaMai$onLeftClickAttack(CallbackInfoReturnable<Boolean> cir) {
        if (isHoldingPistolActive()) {
            ModNetworking.sendShootPacket();
            cir.setReturnValue(false);
        }
    }

    @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
    private void sungHoaMai$onHoldLeftClickBreak(boolean breaking, CallbackInfo ci) {
        if (isHoldingPistolActive()) {
            ci.cancel();
        }
    }

    @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
    private void sungHoaMai$onRightClickUse(CallbackInfo ci) {
        if (isHoldingPistolActive()) {
            ci.cancel();
        }
    }
}
