#include <jni.h>
#include <android/log.h>
#include <cstdint>
#include "recomp_stub.h"

#define LOGI(...) __android_log_print(ANDROID_LOG_INFO, "PS2Recomp", __VA_ARGS__)

extern "C" {
uint32_t gs_submit_stub(uint32_t frame);

JNIEXPORT jint JNICALL
Java_com_gisan9_ps2recomp_MainActivity_nativeStepFrame(JNIEnv*, jobject, jint frame) {
    const uint32_t next = ps2recomp::run_frame_stub(static_cast<uint32_t>(frame));
    const uint32_t drawn = gs_submit_stub(next);
    LOGI("frame=%u drawn=%u", next, drawn);
    return static_cast<jint>(drawn);
}
}
