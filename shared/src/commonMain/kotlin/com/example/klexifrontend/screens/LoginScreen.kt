// Title Klexi and Galilea in Black color
                    Text(
                        text = "Galilea",
                        fontSize = 28.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black, // Color negro
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    // Chameleon Avatar Circle Top
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(KlexiColors.SkyLight)
                            .border(3.dp, KlexiColors.PurplePrimary, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        KlexiChameleon(size = 80.dp, equippedAccessory = stateManager.equippedAccessory)
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Título Klexi
                    Text(
                        text = "Klexi",
                        fontSize = 36.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = KlexiColors.TextDark
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    // Etiqueta Alex
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = KlexiColors.PurpleLight
                    ) {
                        Text(
                            text = "Alex",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = KlexiColors.PurplePrimary,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))