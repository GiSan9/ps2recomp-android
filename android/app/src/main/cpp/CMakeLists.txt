cmake_minimum_required(VERSION 3.22.1)
project(ps2recomp_native)

set(CMAKE_CXX_STANDARD 20)
set(CMAKE_CXX_STANDARD_REQUIRED ON)

set(REPO_ROOT_DIR "${CMAKE_CURRENT_SOURCE_DIR}/../../../..")
get_filename_component(REPO_ROOT_DIR "${REPO_ROOT_DIR}" ABSOLUTE)
set(RECOMP_OUT_DIR "${REPO_ROOT_DIR}/recomp_out")
set(RECOMP_STUB_HEADER "${RECOMP_OUT_DIR}/recomp_stub.h")

file(MAKE_DIRECTORY "${RECOMP_OUT_DIR}")
if(NOT EXISTS "${RECOMP_STUB_HEADER}")
    file(WRITE "${RECOMP_STUB_HEADER}"
"#pragma once
#include <cstdint>

namespace ps2recomp {
inline uint32_t run_frame_stub(uint32_t frame) {
    return frame + 1;
}
}  // namespace ps2recomp
")
endif()

add_library(ps2recomp SHARED
    main_native.cpp
    gs_vulkan_stub.cpp
)

target_include_directories(ps2recomp PRIVATE
    "${CMAKE_CURRENT_SOURCE_DIR}"
    "${RECOMP_OUT_DIR}"
)

target_compile_options(ps2recomp PRIVATE
    -O3
    -ffast-math
    -fno-exceptions
)

find_library(log-lib log)
find_library(android-lib android)

target_link_libraries(ps2recomp PRIVATE
    ${log-lib}
    ${android-lib}
)
