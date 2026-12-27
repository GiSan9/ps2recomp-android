#pragma once
#include <cstdint>

namespace ps2recomp {
inline uint32_t run_frame_stub(uint32_t frame) {
    return frame + 1;
}
}  // namespace ps2recomp
