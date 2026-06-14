#!/bin/zsh
~/Library/Android/sdk/emulator/emulator -avd Pixel_7 -dns-server 8.8.8.8,8.8.4.4 &
echo "Emulateur Pixel 7 lancé avec DNS Google (8.8.8.8)"
