#include <cstdint>

extern "C" uint32_t gs_submit_stub(uint32_t frame) {
    // Tempatkan command buffer Vulkan / GLES untuk GS GIF packets di sini
    return frame;
}
